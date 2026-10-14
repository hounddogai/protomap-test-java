package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

public final class LiquidityRules {
    private LiquidityRules() {}

    /** Starts a liquidity rule in status draft. */
    public static LiquidityRule newLiquidityRule(String code, String label) {
        return new LiquidityRule(code, label, 0, "", "", LiquidityRuleStatus.DRAFT);
    }
}
