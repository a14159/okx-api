package io.contek.invoker.okx.api.websocket;

import io.contek.invoker.commons.actor.IActor;
import io.contek.invoker.commons.websocket.AnyWebSocketMessage;
import io.contek.invoker.commons.websocket.BaseWebSocketApi;
import io.contek.invoker.commons.websocket.WebSocketIllegalStateException;
import io.contek.invoker.commons.websocket.WebSocketRuntimeException;
import io.contek.invoker.okx.api.websocket.common.WebSocketGeneralResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.annotation.concurrent.ThreadSafe;

import static io.contek.invoker.okx.api.websocket.common.constants.WebSocketInboundKeys._error;
import static io.contek.invoker.okx.api.websocket.common.constants.WebSocketInboundKeys._notice;

@ThreadSafe
public abstract class WebSocketApi extends BaseWebSocketApi {

  private static final Logger log = LogManager.getLogger(WebSocketApi.class);

  protected WebSocketApi(String name, IActor actor) {
    super(
        actor,
        WebSocketMessageParser.getInstance(),
        new WebSocketAuthenticator(actor.getCredential(), actor.getClock()),
        new WebSocketLiveKeeper(name, actor.getClock()));
  }

  @Override
  protected final void checkErrorMessage(AnyWebSocketMessage message)
      throws WebSocketRuntimeException {
    if (message instanceof WebSocketGeneralResponse response) {
      if (_error.equals(response.event)) {
        throw new WebSocketIllegalStateException(response.code + ": " + response.msg);
      }
      // Advisories that leave the connection open, such as 64010 (port 8443 retirement) or 64008 (a service
      // upgrade will close the connection soon, and the heartbeat then reconnects).
      if (_notice.equals(response.event)) {
        log.warn("OKX notice {}: {}", response.code, response.msg);
      }
    }
  }
}
