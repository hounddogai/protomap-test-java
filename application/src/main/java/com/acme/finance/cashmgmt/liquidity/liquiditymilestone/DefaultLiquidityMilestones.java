package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.HashMap;

public final class DefaultLiquidityMilestones {
    private DefaultLiquidityMilestones() {}

    /** Starts a default liquidity milestone in status proposed. */
    public static DefaultLiquidityMilestone newDefaultLiquidityMilestone(String code, String name) {
        return new DefaultLiquidityMilestone(
                code,
                name,
                0,
                new HashMap<>(),
                0,
                0.0,
                0,
                0.0,
                0.0,
                0.0,
                "",
                DefaultLiquidityMilestoneStatus.PROPOSED);
    }
}
