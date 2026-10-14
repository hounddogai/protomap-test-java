package com.acme.finance.revrec.performanceobligation.claim;

public final class PerformanceObligationClaims {
    private PerformanceObligationClaims() {}

    /** Starts a performance obligation claim in status planned. */
    public static PerformanceObligationClaim newPerformanceObligationClaim(String code, String label) {
        return new PerformanceObligationClaim(
                code,
                label,
                0,
                "",
                0.0,
                0.0,
                "",
                0.0,
                PerformanceObligationClaimStatus.PLANNED);
    }
}
