package com.acme.finance.taxops.filing.threshold;

public final class FilingRules {
    private FilingRules() {}

    /** Starts a filing rule in status created. */
    public static FilingRule newFilingRule(String code, String label) {
        return new FilingRule(code, label, 0.0, 0.0, "", FilingRuleStatus.CREATED);
    }
}
