package com.acme.finance.spendctl.spendlimit.milestone;

public final class CappedSpendLimitMilestones {
    private CappedSpendLimitMilestones() {}

    /** Starts a capped spend limit milestone in status open. */
    public static CappedSpendLimitMilestone newCappedSpendLimitMilestone(String code, String label) {
        return new CappedSpendLimitMilestone(code, label, 0, "", 0, 0.0, "", CappedSpendLimitMilestoneStatus.OPEN);
    }
}
