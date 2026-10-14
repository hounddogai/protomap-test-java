package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

public final class AdaptivePerformanceObligationPolicies {
    private AdaptivePerformanceObligationPolicies() {}

    /** Starts a adaptive performance obligation policy in status created. */
    public static AdaptivePerformanceObligationPolicy newAdaptivePerformanceObligationPolicy(String code, String label) {
        return new AdaptivePerformanceObligationPolicy(
                code,
                label,
                0.0,
                0.0,
                "",
                0,
                "",
                0.0,
                AdaptivePerformanceObligationPolicyStatus.CREATED);
    }
}
