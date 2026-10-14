package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationTierRules {
    private PerformanceObligationTierRules() {}

    public static PerformanceObligationTierValidator defaultPerformanceObligationTierValidator() {
        return new PerformanceObligationTierValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationTierRequiredReviewerRule("performance obligation tier needs a value"),
                        new PerformanceObligationTierRequiredCodeRule("performance obligation tier needs a value"),
                        new PerformanceObligationTierBookingDateRangeRule(32, 32),
                        new PerformanceObligationTierNameLengthRule(16))));
    }
}
