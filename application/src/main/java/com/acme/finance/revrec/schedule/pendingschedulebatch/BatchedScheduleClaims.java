package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.HashMap;

public final class BatchedScheduleClaims {
    private BatchedScheduleClaims() {}

    /** Starts a batched schedule claim in status idle. */
    public static BatchedScheduleClaim newBatchedScheduleClaim(String code, String name) {
        return new BatchedScheduleClaim(
                code,
                name,
                "",
                new HashMap<>(),
                "",
                "",
                "",
                0.0,
                BatchedScheduleClaimStatus.IDLE);
    }
}
