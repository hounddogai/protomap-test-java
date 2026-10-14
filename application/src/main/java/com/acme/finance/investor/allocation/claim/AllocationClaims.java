package com.acme.finance.investor.allocation.claim;

public final class AllocationClaims {
    private AllocationClaims() {}

    /** Starts a allocation claim in status idle. */
    public static AllocationClaim newAllocationClaim(String code, String label) {
        return new AllocationClaim(code, label, "", "", "", 0.0, "", false, 0.0, false, AllocationClaimStatus.IDLE);
    }
}
