package com.acme.finance.regreport.statutoryreturn.claim;

public final class BatchedStatutoryReturnClaims {
    private BatchedStatutoryReturnClaims() {}

    /** Starts a batched statutory return claim in status created. */
    public static BatchedStatutoryReturnClaim newBatchedStatutoryReturnClaim(String code, String label) {
        return new BatchedStatutoryReturnClaim(
                code,
                label,
                "",
                0,
                0.0,
                0,
                "",
                BatchedStatutoryReturnClaimStatus.CREATED);
    }
}
