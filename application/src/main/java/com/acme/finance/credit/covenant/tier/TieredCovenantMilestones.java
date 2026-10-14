package com.acme.finance.credit.covenant.tier;

public final class TieredCovenantMilestones {
    private TieredCovenantMilestones() {}

    /** Starts a tiered covenant milestone in status draft. */
    public static TieredCovenantMilestone newTieredCovenantMilestone(String code, String name) {
        return new TieredCovenantMilestone(code, name, "", 0, "", false, false, TieredCovenantMilestoneStatus.DRAFT);
    }
}
