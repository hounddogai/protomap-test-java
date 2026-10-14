package com.acme.finance.closeops.periodclose.closeallocation;

public final class StrictPeriodCloseMilestones {
    private StrictPeriodCloseMilestones() {}

    /** Starts a strict period close milestone in status created. */
    public static StrictPeriodCloseMilestone newStrictPeriodCloseMilestone(String code, String label) {
        return new StrictPeriodCloseMilestone(code, label, 0, "", 0.0, StrictPeriodCloseMilestoneStatus.CREATED);
    }
}
