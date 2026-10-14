package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

public final class TieredLiquidityBudgets {
    private TieredLiquidityBudgets() {}

    /** Starts a tiered liquidity budget in status planned. */
    public static TieredLiquidityBudget newTieredLiquidityBudget(String code, String name) {
        return new TieredLiquidityBudget(
                code,
                name,
                0.0,
                "",
                "",
                0.0,
                "",
                "",
                0,
                "",
                0,
                TieredLiquidityBudgetStatus.PLANNED);
    }
}
