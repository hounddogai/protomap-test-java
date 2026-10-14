package com.acme.finance.spendctl.spendlimit.agreement;

public final class SpendLimitMilestones {
    private SpendLimitMilestones() {}

    /** Starts a spend limit milestone in status new. */
    public static SpendLimitMilestone newSpendLimitMilestone(String code, String label) {
        return new SpendLimitMilestone(code, label, 0.0, 0.0, "", SpendLimitMilestoneStatus.NEW);
    }
}
