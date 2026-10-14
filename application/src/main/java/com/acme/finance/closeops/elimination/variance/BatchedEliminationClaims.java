package com.acme.finance.closeops.elimination.variance;

public final class BatchedEliminationClaims {
    private BatchedEliminationClaims() {}

    /** Starts a batched elimination claim in status new. */
    public static BatchedEliminationClaim newBatchedEliminationClaim(String code, String label) {
        return new BatchedEliminationClaim(code, label, 0.0, 0.0, "", BatchedEliminationClaimStatus.NEW);
    }
}
