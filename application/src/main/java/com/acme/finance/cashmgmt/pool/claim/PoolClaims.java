package com.acme.finance.cashmgmt.pool.claim;

public final class PoolClaims {
    private PoolClaims() {}

    /** Starts a pool claim in status open. */
    public static PoolClaim newPoolClaim(String code, String label) {
        return new PoolClaim(code, label, "", 0.0, "", false, "", 0.0, "", PoolClaimStatus.OPEN);
    }
}
