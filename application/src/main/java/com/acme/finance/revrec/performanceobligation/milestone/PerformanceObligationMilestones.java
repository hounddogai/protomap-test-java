package com.acme.finance.revrec.performanceobligation.milestone;

public final class PerformanceObligationMilestones {
    private PerformanceObligationMilestones() {}

    /** Starts a performance obligation milestone in status proposed. */
    public static PerformanceObligationMilestone newPerformanceObligationMilestone(String code, String name) {
        return new PerformanceObligationMilestone(
                code,
                name,
                "",
                0,
                "",
                "",
                PerformanceObligationMilestoneStatus.PROPOSED);
    }
}
