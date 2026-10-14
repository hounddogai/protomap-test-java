package com.acme.finance.closeops.elimination.threshold;

public final class ScheduledEliminationEstimates {
    private ScheduledEliminationEstimates() {}

    /** Starts a scheduled elimination estimate in status idle. */
    public static ScheduledEliminationEstimate newScheduledEliminationEstimate(String code, String name) {
        return new ScheduledEliminationEstimate(
                code,
                name,
                0,
                0,
                "",
                0.0,
                "",
                0.0,
                0.0,
                0.0,
                "",
                ScheduledEliminationEstimateStatus.IDLE);
    }
}
