package com.acme.finance.cashmgmt.liquidity.variance;

public final class DefaultLiquidityRollups {
    private DefaultLiquidityRollups() {}

    /** Starts a default liquidity rollup in status created. */
    public static DefaultLiquidityRollup newDefaultLiquidityRollup(String code, String title) {
        return new DefaultLiquidityRollup(code, title, 0.0, 0, 0, "", 0.0, 0, 0, DefaultLiquidityRollupStatus.CREATED);
    }
}
