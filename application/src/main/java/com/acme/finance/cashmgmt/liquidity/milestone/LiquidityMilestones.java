package com.acme.finance.cashmgmt.liquidity.milestone;

public final class LiquidityMilestones {
    private LiquidityMilestones() {}

    /** Starts a liquidity milestone in status requested. */
    public static LiquidityMilestone newLiquidityMilestone(String code, String title) {
        return new LiquidityMilestone(code, title, "", "", 0, 0.0, 0.0, 0.0, 0, "", LiquidityMilestoneStatus.REQUESTED);
    }
}
