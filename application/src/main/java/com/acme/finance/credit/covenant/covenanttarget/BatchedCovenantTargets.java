package com.acme.finance.credit.covenant.covenanttarget;

import java.util.ArrayList;

public final class BatchedCovenantTargets {
    private BatchedCovenantTargets() {}

    /** Starts a batched covenant target in status proposed. */
    public static BatchedCovenantTarget newBatchedCovenantTarget(String code, String label) {
        return new BatchedCovenantTarget(
                code,
                label,
                0,
                0.0,
                new ArrayList<>(),
                0.0,
                BatchedCovenantTargetStatus.PROPOSED);
    }
}
