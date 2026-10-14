package com.acme.finance.cashmgmt.liquidity.request;

import java.util.HashMap;

public final class LiquidityRequests {
    private LiquidityRequests() {}

    /** Starts a liquidity request in status new. */
    public static LiquidityRequest newLiquidityRequest(String code, String label) {
        return new LiquidityRequest(
                code,
                label,
                false,
                0.0,
                0,
                new HashMap<>(),
                0.0,
                0,
                0,
                "",
                "",
                LiquidityRequestStatus.NEW);
    }
}
