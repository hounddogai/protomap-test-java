package com.acme.finance.closeops.periodclose.budget;

public final class BatchedPeriodCloseMilestones {
    private BatchedPeriodCloseMilestones() {}

    /** Starts a batched period close milestone in status draft. */
    public static BatchedPeriodCloseMilestone newBatchedPeriodCloseMilestone(String code, String title) {
        return new BatchedPeriodCloseMilestone(
                code,
                title,
                0,
                false,
                0.0,
                0.0,
                BatchedPeriodCloseMilestoneStatus.DRAFT);
    }
}
