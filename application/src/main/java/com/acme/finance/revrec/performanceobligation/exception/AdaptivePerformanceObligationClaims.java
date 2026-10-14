package com.acme.finance.revrec.performanceobligation.exception;

import java.util.HashMap;

public final class AdaptivePerformanceObligationClaims {
    private AdaptivePerformanceObligationClaims() {}

    /** Starts a adaptive performance obligation claim in status created. */
    public static AdaptivePerformanceObligationClaim newAdaptivePerformanceObligationClaim(String code, String name) {
        return new AdaptivePerformanceObligationClaim(
                code,
                name,
                0.0,
                "",
                "",
                new HashMap<>(),
                0,
                AdaptivePerformanceObligationClaimStatus.CREATED);
    }
}
