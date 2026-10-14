package com.acme.finance.cashmgmt.liquidity.budget;

public final class LiquidityBudgets {
    private LiquidityBudgets() {}

    /** Starts a liquidity budget in status requested. */
    public static LiquidityBudget newLiquidityBudget(String code, String title) {
        return new LiquidityBudget(code, title, false, "", "", 0.0, LiquidityBudgetStatus.REQUESTED);
    }
}
