package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;

public final class BatchedLeaseMilestones {
    private BatchedLeaseMilestones() {}

    /** Starts a batched lease milestone in status created. */
    public static BatchedLeaseMilestone newBatchedLeaseMilestone(String code, String title) {
        return new BatchedLeaseMilestone(
                code,
                title,
                0.0,
                "",
                "",
                0,
                "",
                0,
                new ArrayList<>(),
                0.0,
                BatchedLeaseMilestoneStatus.CREATED);
    }
}
