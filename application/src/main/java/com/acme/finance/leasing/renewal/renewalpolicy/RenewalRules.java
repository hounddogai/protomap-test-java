package com.acme.finance.leasing.renewal.renewalpolicy;

public final class RenewalRules {
    private RenewalRules() {}

    /** Starts a renewal rule in status proposed. */
    public static RenewalRule newRenewalRule(String code, String name) {
        return new RenewalRule(code, name, "", "", 0.0, "", "", RenewalRuleStatus.PROPOSED);
    }
}
