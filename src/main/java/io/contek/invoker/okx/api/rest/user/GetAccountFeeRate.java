package io.contek.invoker.okx.api.rest.user;

import io.contek.invoker.commons.actor.IActor;
import io.contek.invoker.commons.rest.RestContext;
import io.contek.invoker.commons.rest.RestMethod;
import io.contek.invoker.commons.rest.RestParams;
import io.contek.invoker.okx.api.common._FeeRate;
import io.contek.invoker.okx.api.rest.common.ResponseWrapper;

import javax.annotation.concurrent.NotThreadSafe;

import static io.contek.invoker.commons.rest.RestMethod.GET;
import static java.util.Objects.requireNonNull;

@NotThreadSafe
public final class GetAccountFeeRate extends UserRestRequest<GetAccountFeeRate.Response> {

  private String instType;
  private String instId;
  private String instFamily;
  private String groupId;

  GetAccountFeeRate(IActor actor, RestContext context) {
    super(actor, context);
  }

  /** For SPOT and MARGIN; use instFamily for SWAP, FUTURES and OPTION. */
  public GetAccountFeeRate setInstId(String instId) {
    this.instId = instId;
    return this;
  }

  /** For SWAP, FUTURES and OPTION; use instId for SPOT and MARGIN. */
  public GetAccountFeeRate setInstFamily(String instFamily) {
    this.instFamily = instFamily;
    return this;
  }

  /**
   * Selects by fee group ({@link io.contek.invoker.okx.api.common._Instrument#groupId}) of the instType. Do not
   * combine it with instId or instFamily: OKX rejects that with error 50016, even when they match.
   */
  public GetAccountFeeRate setGroupId(String groupId) {
    this.groupId = groupId;
    return this;
  }

  public GetAccountFeeRate setInstType(String instType) {
    this.instType = instType;
    return this;
  }

  @Override
  protected RestMethod getMethod() {
    return GET;
  }

  @Override
  protected String getEndpointPath() {
    return "/api/v5/account/trade-fee";
  }

  @Override
  protected RestParams getParams() {
    RestParams.Builder builder = RestParams.newBuilder();

    requireNonNull(instType);
    builder.add("instType", instType);

    if (instId != null) {
      builder.add("instId", instId);
    }

    if (instFamily != null) {
      builder.add("instFamily", instFamily);
    }

    if (groupId != null) {
      builder.add("groupId", groupId);
    }

    return builder.build();
  }

  @Override
  protected Class<Response> getResponseType() {
    return Response.class;
  }

  @NotThreadSafe
  public static final class Response extends ResponseWrapper<_FeeRate> {}
}
