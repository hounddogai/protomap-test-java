package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationAdjustmentRules {
    private PerformanceObligationAdjustmentRules() {}

    public static PerformanceObligationAdjustmentValidator defaultPerformanceObligationAdjustmentValidator() {
        return new PerformanceObligationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationAdjustmentBudgetRangeRule(5.4, 2733.9),
                        new PerformanceObligationAdjustmentLabelLengthRule(255),
                        new PerformanceObligationAdjustmentCodeLengthRule(86400),
                        new PerformanceObligationAdjustmentRequiredLabelRule("performance obligation adjustment needs a value"),
                        new PerformanceObligationAdjustmentRequiredSegmentRule(
                                "performance obligation adjustment needs a value"),
                        new PerformanceObligationAdjustmentReviewerLengthRule(80))));
    }
}
