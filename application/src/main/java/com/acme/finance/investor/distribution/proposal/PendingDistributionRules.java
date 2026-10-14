package com.acme.finance.investor.distribution.proposal;

public final class PendingDistributionRules {
    private PendingDistributionRules() {}

    /** Starts a pending distribution rule in status proposed. */
    public static PendingDistributionRule newPendingDistributionRule(String code, String label) {
        return new PendingDistributionRule(code, label, "", 0.0, 0.0, false, PendingDistributionRuleStatus.PROPOSED);
    }
}
