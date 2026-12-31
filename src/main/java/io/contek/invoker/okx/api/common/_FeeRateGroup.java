package io.contek.invoker.okx.api.common;

import javax.annotation.concurrent.NotThreadSafe;

/**
 * Rates of one instrument fee group ({@link _Instrument#groupId}); negative is a charge, positive a rebate. For instType
 * EVENTS, taker and maker are not rates but the K1 and K2 parameters of OKX's fee formula.
 */
@NotThreadSafe
public class _FeeRateGroup {

    public String groupId;
    public Double maker;
    public Double taker;
    /** Maker rate of RPI orders; empty when the instrument does not support them. */
    public String rpiMaker;
}
