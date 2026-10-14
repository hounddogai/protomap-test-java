package com.acme.finance.cashmgmt.pool.rule;

public final class PendingPoolRules {
    private PendingPoolRules() {}

    /** Starts a pending pool rule in status new. */
    public static PendingPoolRule newPendingPoolRule(String code, String name) {
        return new PendingPoolRule(code, name, "", 0.0, "", 0, 0.0, 0, 0, 0, 0.0, PendingPoolRuleStatus.NEW);
    }
}
