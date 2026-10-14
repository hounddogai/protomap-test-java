package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.HashMap;

public final class LiquidityRollups {
    private LiquidityRollups() {}

    /** Starts a liquidity rollup in status requested. */
    public static LiquidityRollup newLiquidityRollup(String code, String name) {
        return new LiquidityRollup(
                code,
                name,
                new ArrayList<>(),
                new HashMap<>(),
                0,
                "",
                LiquidityRollupStatus.REQUESTED);
    }
}
