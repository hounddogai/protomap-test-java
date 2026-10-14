package com.acme.finance.investor.distribution.claim;

public final class DistributionClaims {
    private DistributionClaims() {}

    /** Starts a distribution claim in status created. */
    public static DistributionClaim newDistributionClaim(String code, String name) {
        return new DistributionClaim(code, name, 0.0, 0, 0.0, 0.0, 0, "", DistributionClaimStatus.CREATED);
    }
}
