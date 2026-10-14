package com.acme.finance.leasing.amortization.rule;

public final class AmortizationRules {
    private AmortizationRules() {}

    /** Starts a amortization rule in status created. */
    public static AmortizationRule newAmortizationRule(String code, String title) {
        return new AmortizationRule(code, title, 0, "", 0, 0.0, 0, AmortizationRuleStatus.CREATED);
    }
}
