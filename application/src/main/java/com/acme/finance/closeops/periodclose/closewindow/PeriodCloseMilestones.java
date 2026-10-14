package com.acme.finance.closeops.periodclose.closewindow;

public final class PeriodCloseMilestones {
    private PeriodCloseMilestones() {}

    /** Starts a period close milestone in status proposed. */
    public static PeriodCloseMilestone newPeriodCloseMilestone(String code, String title) {
        return new PeriodCloseMilestone(
                code,
                title,
                0,
                0,
                0,
                false,
                0,
                0.0,
                "",
                0,
                PeriodCloseMilestoneStatus.PROPOSED);
    }
}
