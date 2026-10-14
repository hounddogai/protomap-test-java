package com.acme.finance.cashmgmt.liquidity.variance;

public final class RollingLiquidityGroups {
    private RollingLiquidityGroups() {}

    /** Starts a rolling liquidity group in status proposed. */
    public static RollingLiquidityGroup newRollingLiquidityGroup(String code, String title) {
        return new RollingLiquidityGroup(code, title, "", 0, "", RollingLiquidityGroupStatus.PROPOSED);
    }
}
