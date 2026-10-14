package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationReviewRules {
    private PerformanceObligationReviewRules() {}

    public static PerformanceObligationReviewValidator defaultPerformanceObligationReviewValidator() {
        return new PerformanceObligationReviewValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationReviewValueDateRangeRule(32, 32),
                        new PerformanceObligationReviewScoreRangeRule(9.7, 3280.7),
                        new PerformanceObligationReviewNameLengthRule(16),
                        new PerformanceObligationReviewCodeLengthRule(16),
                        new PerformanceObligationReviewEntityCodeLengthRule(80))));
    }
}
