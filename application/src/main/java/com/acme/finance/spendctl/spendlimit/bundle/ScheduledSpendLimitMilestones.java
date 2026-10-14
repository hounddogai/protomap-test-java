package com.acme.finance.spendctl.spendlimit.bundle;

public final class ScheduledSpendLimitMilestones {
    private ScheduledSpendLimitMilestones() {}

    /** Starts a scheduled spend limit milestone in status draft. */
    public static ScheduledSpendLimitMilestone newScheduledSpendLimitMilestone(String code, String name) {
        return new ScheduledSpendLimitMilestone(
                code,
                name,
                "",
                0,
                0,
                0.0,
                0.0,
                0.0,
                "",
                "",
                ScheduledSpendLimitMilestoneStatus.DRAFT);
    }
}
