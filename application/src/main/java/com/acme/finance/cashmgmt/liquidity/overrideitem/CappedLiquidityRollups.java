package com.acme.finance.cashmgmt.liquidity.overrideitem;

public final class CappedLiquidityRollups {
    private CappedLiquidityRollups() {}

    /** Starts a capped liquidity rollup in status open. */
    public static CappedLiquidityRollup newCappedLiquidityRollup(String code, String label) {
        return new CappedLiquidityRollup(code, label, 0.0, 0.0, 0.0, 0, CappedLiquidityRollupStatus.OPEN);
    }
}
