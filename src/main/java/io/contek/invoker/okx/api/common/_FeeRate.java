package io.contek.invoker.okx.api.common;

import javax.annotation.concurrent.NotThreadSafe;
import java.util.List;

@NotThreadSafe
public class _FeeRate {

    public String level;
    /** Rates per instrument fee group; replaces the maker and taker fields below, which OKX deprecated. */
    public List<_FeeRateGroup> feeGroup;
    @Deprecated
    public Double taker;
    @Deprecated
    public Double maker;
    @Deprecated
    public String takerU;
    @Deprecated
    public String makerU;
    public String delivery;
    public String exercise;
    public String instType;
    public long ts;
}
