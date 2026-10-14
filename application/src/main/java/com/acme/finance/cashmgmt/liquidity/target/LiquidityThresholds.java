package com.acme.finance.cashmgmt.liquidity.target;

import java.util.ArrayList;

public final class LiquidityThresholds {
    private LiquidityThresholds() {}

    /** Starts a liquidity threshold in status draft. */
    public static LiquidityThreshold newLiquidityThreshold(String code, String name) {
        return new LiquidityThreshold(code, name, "", 0, 0.0, "", new ArrayList<>(), LiquidityThresholdStatus.DRAFT);
    }
}
