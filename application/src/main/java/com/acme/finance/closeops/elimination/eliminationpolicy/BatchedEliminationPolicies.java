package com.acme.finance.closeops.elimination.eliminationpolicy;

public final class BatchedEliminationPolicies {
    private BatchedEliminationPolicies() {}

    /** Starts a batched elimination policy in status requested. */
    public static BatchedEliminationPolicy newBatchedEliminationPolicy(String code, String label) {
        return new BatchedEliminationPolicy(
                code,
                label,
                false,
                "",
                "",
                "",
                0,
                false,
                0.0,
                BatchedEliminationPolicyStatus.REQUESTED);
    }
}
