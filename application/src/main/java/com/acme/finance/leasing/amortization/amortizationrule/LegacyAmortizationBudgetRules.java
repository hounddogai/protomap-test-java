package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAmortizationBudgetRules {
    private LegacyAmortizationBudgetRules() {}

    public static LegacyAmortizationBudgetValidator defaultLegacyAmortizationBudgetValidator() {
        return new LegacyAmortizationBudgetValidator(
                new ArrayList<>(List.of(
                        new LegacyAmortizationBudgetCodePrefixRule("OPS"),
                        new LegacyAmortizationBudgetRatioRangeRule(0.3, 4772.2),
                        new LegacyAmortizationBudgetRequiredTitleRule("legacy amortization budget needs this field"))));
    }
}
