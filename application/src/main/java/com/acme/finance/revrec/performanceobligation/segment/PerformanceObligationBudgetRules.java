package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationBudgetRules {
    private PerformanceObligationBudgetRules() {}

    public static PerformanceObligationBudgetValidator defaultPerformanceObligationBudgetValidator() {
        return new PerformanceObligationBudgetValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationBudgetLocaleLengthRule(120),
                        new PerformanceObligationBudgetTenorDaysRangeRule(16, 80),
                        new PerformanceObligationBudgetTitleLengthRule(1000),
                        new PerformanceObligationBudgetRequiredLocaleRule("performance obligation budget needs an entry"))));
    }
}
