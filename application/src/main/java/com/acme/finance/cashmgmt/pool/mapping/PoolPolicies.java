package com.acme.finance.cashmgmt.pool.mapping;

public final class PoolPolicies {
    private PoolPolicies() {}

    /** Starts a pool policy in status new. */
    public static PoolPolicy newPoolPolicy(String code, String title) {
        return new PoolPolicy(code, title, false, 0, "", 0.0, 0.0, "", 0, PoolPolicyStatus.NEW);
    }
}
