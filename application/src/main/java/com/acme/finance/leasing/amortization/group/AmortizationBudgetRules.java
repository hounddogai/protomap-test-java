package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationBudgetRules {
    private AmortizationBudgetRules() {}

    public static AmortizationBudgetValidator defaultAmortizationBudgetValidator() {
        return new AmortizationBudgetValidator(
                new ArrayList<>(List.of(
                        new AmortizationBudgetAllowedNameRule(new ArrayList<>()),
                        new AmortizationBudgetMinimumRangeRule(0.2, 4675.6),
                        new AmortizationBudgetCountryLengthRule(86400),
                        new AmortizationBudgetCodePrefixRule("OPS"),
                        new AmortizationBudgetRatioRangeRule(6.6, 3566.3))));
    }
}
