package com.acme.finance.revrec.performanceobligation.claim;

public final class FallbackPerformanceObligationClaims {
    private FallbackPerformanceObligationClaims() {}

    /** Starts a fallback performance obligation claim in status requested. */
    public static FallbackPerformanceObligationClaim newFallbackPerformanceObligationClaim(String code, String name) {
        return new FallbackPerformanceObligationClaim(
                code,
                name,
                "",
                "",
                0,
                "",
                0,
                "",
                0,
                0.0,
                FallbackPerformanceObligationClaimStatus.REQUESTED);
    }
}
