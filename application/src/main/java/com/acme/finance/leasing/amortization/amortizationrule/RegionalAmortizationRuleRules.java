package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAmortizationRuleRules {
    private RegionalAmortizationRuleRules() {}

    public static RegionalAmortizationRuleValidator defaultRegionalAmortizationRuleValidator() {
        return new RegionalAmortizationRuleValidator(
                new ArrayList<>(List.of(
                        new RegionalAmortizationRuleRequiredLabelRule("regional amortization rule needs this field"),
                        new RegionalAmortizationRuleCostCenterLengthRule(120),
                        new RegionalAmortizationRuleExpiresAtRangeRule(16, 86400),
                        new RegionalAmortizationRuleWeightRangeRule(2.3, 1000.7))));
    }
}
