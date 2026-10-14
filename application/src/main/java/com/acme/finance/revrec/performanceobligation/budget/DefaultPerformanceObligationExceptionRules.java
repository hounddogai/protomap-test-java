package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public final class DefaultPerformanceObligationExceptionRules {
    private DefaultPerformanceObligationExceptionRules() {}

    public static DefaultPerformanceObligationExceptionValidator defaultDefaultPerformanceObligationExceptionValidator() {
        return new DefaultPerformanceObligationExceptionValidator(
                new ArrayList<>(List.of(
                        new DefaultPerformanceObligationExceptionCodeLengthRule(120),
                        new DefaultPerformanceObligationExceptionCategoryLengthRule(1000),
                        new DefaultPerformanceObligationExceptionAmountRangeRule(3.4, 3160.2),
                        new DefaultPerformanceObligationExceptionRequiredTitleRule(
                                "default performance obligation exception needs a value"))));
    }
}
