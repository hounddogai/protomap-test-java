package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationAssignmentRules {
    private PerformanceObligationAssignmentRules() {}

    public static PerformanceObligationAssignmentValidator defaultPerformanceObligationAssignmentValidator() {
        return new PerformanceObligationAssignmentValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationAssignmentTaxRateRangeRule(4.4, 825.8),
                        new PerformanceObligationAssignmentUpdatedAtRangeRule(32, 3600),
                        new PerformanceObligationAssignmentRequiredCodeRule("performance obligation assignment needs a value"),
                        new PerformanceObligationAssignmentCodePrefixRule("Q"),
                        new PerformanceObligationAssignmentValueDateRangeRule(64, 3600),
                        new PerformanceObligationAssignmentRegionLengthRule(86400))));
    }
}
