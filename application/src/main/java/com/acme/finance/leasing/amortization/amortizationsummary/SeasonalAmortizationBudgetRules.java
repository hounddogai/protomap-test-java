package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalAmortizationBudgetRules {
    private SeasonalAmortizationBudgetRules() {}

    public static SeasonalAmortizationBudgetValidator defaultSeasonalAmortizationBudgetValidator() {
        return new SeasonalAmortizationBudgetValidator(
                new ArrayList<>(List.of(
                        new SeasonalAmortizationBudgetGraceDaysRangeRule(80, 255),
                        new SeasonalAmortizationBudgetApprovalLimitRangeRule(5.0, 1494.5),
                        new SeasonalAmortizationBudgetCodeLengthRule(1000),
                        new SeasonalAmortizationBudgetAllowedContactEmailRule(new ArrayList<>()),
                        new SeasonalAmortizationBudgetRequiredCodeRule("seasonal amortization budget needs this field"))));
    }
}
