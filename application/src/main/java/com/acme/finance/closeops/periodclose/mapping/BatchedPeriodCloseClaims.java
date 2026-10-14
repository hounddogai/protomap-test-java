package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;

public final class BatchedPeriodCloseClaims {
    private BatchedPeriodCloseClaims() {}

    /** Starts a batched period close claim in status draft. */
    public static BatchedPeriodCloseClaim newBatchedPeriodCloseClaim(String code, String title) {
        return new BatchedPeriodCloseClaim(
                code,
                title,
                0.0,
                0.0,
                "",
                "",
                0.0,
                new ArrayList<>(),
                0,
                BatchedPeriodCloseClaimStatus.DRAFT);
    }
}
