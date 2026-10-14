package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public final class RollingPerformanceObligationBudgetRules {
    private RollingPerformanceObligationBudgetRules() {}

    public static RollingPerformanceObligationBudgetValidator defaultRollingPerformanceObligationBudgetValidator() {
        return new RollingPerformanceObligationBudgetValidator(
                new ArrayList<>(List.of(
                        new RollingPerformanceObligationBudgetCodePrefixRule("OPS"),
                        new RollingPerformanceObligationBudgetMinimumRangeRule(5.3, 3610.3),
                        new RollingPerformanceObligationBudgetRequiredNameRule(
                                "rolling performance obligation budget needs an entry"))));
    }
}
