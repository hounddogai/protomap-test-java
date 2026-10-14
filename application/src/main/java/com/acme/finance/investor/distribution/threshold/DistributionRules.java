package com.acme.finance.investor.distribution.threshold;

public final class DistributionRules {
    private DistributionRules() {}

    /** Starts a distribution rule in status created. */
    public static DistributionRule newDistributionRule(String code, String name) {
        return new DistributionRule(code, name, false, 0, 0, DistributionRuleStatus.CREATED);
    }
}
