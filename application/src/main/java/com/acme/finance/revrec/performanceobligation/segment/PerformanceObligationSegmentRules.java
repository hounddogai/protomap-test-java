package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationSegmentRules {
    private PerformanceObligationSegmentRules() {}

    public static PerformanceObligationSegmentValidator defaultPerformanceObligationSegmentValidator() {
        return new PerformanceObligationSegmentValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationSegmentLabelLengthRule(255),
                        new PerformanceObligationSegmentAllowedReviewerRule(new ArrayList<>(List.of("pending", "scheduled"))),
                        new PerformanceObligationSegmentRequiredFiscalPeriodRule("performance obligation segment needs a value"),
                        new PerformanceObligationSegmentReviewerLengthRule(255))));
    }
}
