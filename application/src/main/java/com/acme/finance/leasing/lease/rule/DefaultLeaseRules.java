package com.acme.finance.leasing.lease.rule;

public final class DefaultLeaseRules {
    private DefaultLeaseRules() {}

    /** Starts a default lease rule in status open. */
    public static DefaultLeaseRule newDefaultLeaseRule(String code, String label) {
        return new DefaultLeaseRule(code, label, 0, "", 0.0, "", 0, DefaultLeaseRuleStatus.OPEN);
    }
}
