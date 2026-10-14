package com.acme.finance.cashmgmt.pool.poolbudget;

public final class FallbackPoolPolicies {
    private FallbackPoolPolicies() {}

    /** Starts a fallback pool policy in status proposed. */
    public static FallbackPoolPolicy newFallbackPoolPolicy(String code, String title) {
        return new FallbackPoolPolicy(code, title, 0, 0.0, 0, FallbackPoolPolicyStatus.PROPOSED);
    }
}
