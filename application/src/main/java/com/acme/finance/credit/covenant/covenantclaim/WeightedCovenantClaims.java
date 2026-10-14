package com.acme.finance.credit.covenant.covenantclaim;

public final class WeightedCovenantClaims {
    private WeightedCovenantClaims() {}

    /** Starts a weighted covenant claim in status open. */
    public static WeightedCovenantClaim newWeightedCovenantClaim(String code, String title) {
        return new WeightedCovenantClaim(code, title, 0.0, 0, 0.0, 0.0, "", WeightedCovenantClaimStatus.OPEN);
    }
}
