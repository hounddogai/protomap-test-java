package com.acme.finance.cashmgmt.pool.milestone;

public final class PoolRules {
    private PoolRules() {}

    /** Starts a pool rule in status requested. */
    public static PoolRule newPoolRule(String code, String label) {
        return new PoolRule(code, label, "", "", 0.0, PoolRuleStatus.REQUESTED);
    }
}
