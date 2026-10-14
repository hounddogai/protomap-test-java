package com.acme.finance.leasing.amortization.amortizationrule;

public final class RegionalAmortizationRules {
    private RegionalAmortizationRules() {}

    /** Starts a regional amortization rule in status idle. */
    public static RegionalAmortizationRule newRegionalAmortizationRule(String code, String label) {
        return new RegionalAmortizationRule(code, label, "", 0, 0.0, 0.0, 0, "", RegionalAmortizationRuleStatus.IDLE);
    }
}
