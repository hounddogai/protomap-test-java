package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;

public final class BatchedEliminationVariances {
    private BatchedEliminationVariances() {}

    /** Starts a batched elimination variance in status planned. */
    public static BatchedEliminationVariance newBatchedEliminationVariance(String code, String name) {
        return new BatchedEliminationVariance(
                code,
                name,
                0.0,
                0.0,
                0.0,
                new ArrayList<>(),
                false,
                BatchedEliminationVarianceStatus.PLANNED);
    }
}
