package com.acme.finance.leasing.lease.preference;

public final class LeaseRules {
    private LeaseRules() {}

    /** Starts a lease rule in status created. */
    public static LeaseRule newLeaseRule(String code, String name) {
        return new LeaseRule(code, name, 0.0, 0.0, 0.0, "", "", "", "", 0, 0, LeaseRuleStatus.CREATED);
    }
}
