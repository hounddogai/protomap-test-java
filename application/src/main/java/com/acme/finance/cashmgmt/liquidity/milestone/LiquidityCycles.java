package com.acme.finance.cashmgmt.liquidity.milestone;

public final class LiquidityCycles {
    private LiquidityCycles() {}

    /** Starts a liquidity cycle in status draft. */
    public static LiquidityCycle newLiquidityCycle(String code, String label) {
        return new LiquidityCycle(code, label, "", 0, 0, "", 0.0, 0, 0.0, LiquidityCycleStatus.DRAFT);
    }
}
