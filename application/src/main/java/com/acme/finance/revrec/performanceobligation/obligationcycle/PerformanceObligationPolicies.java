package com.acme.finance.revrec.performanceobligation.obligationcycle;

public final class PerformanceObligationPolicies {
    private PerformanceObligationPolicies() {}

    /** Starts a performance obligation policy in status open. */
    public static PerformanceObligationPolicy newPerformanceObligationPolicy(String code, String name) {
        return new PerformanceObligationPolicy(
                code,
                name,
                "",
                "",
                "",
                0,
                0.0,
                "",
                PerformanceObligationPolicyStatus.OPEN);
    }
}
