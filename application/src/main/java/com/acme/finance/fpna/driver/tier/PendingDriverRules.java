package com.acme.finance.fpna.driver.tier;

public final class PendingDriverRules {
    private PendingDriverRules() {}

    /** Starts a pending driver rule in status proposed. */
    public static PendingDriverRule newPendingDriverRule(String code, String label) {
        return new PendingDriverRule(code, label, "", 0.0, "", 0, "", 0, "", "", PendingDriverRuleStatus.PROPOSED);
    }
}
