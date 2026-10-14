package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class StrictPerformanceObligationPlanRules {
    private StrictPerformanceObligationPlanRules() {}

    public static StrictPerformanceObligationPlanValidator defaultStrictPerformanceObligationPlanValidator() {
        return new StrictPerformanceObligationPlanValidator(
                new ArrayList<>(List.of(
                        new StrictPerformanceObligationPlanAmountRangeRule(4.1, 3950.0),
                        new StrictPerformanceObligationPlanRequiredInvoiceRefRule(
                                "strict performance obligation plan needs an entry"),
                        new StrictPerformanceObligationPlanTitleLengthRule(16),
                        new StrictPerformanceObligationPlanCodeLengthRule(86400),
                        new StrictPerformanceObligationPlanScoreRangeRule(3.7, 466.5))));
    }
}
