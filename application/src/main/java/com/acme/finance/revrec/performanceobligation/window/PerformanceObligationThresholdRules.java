package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationThresholdRules {
    private PerformanceObligationThresholdRules() {}

    public static PerformanceObligationThresholdValidator defaultPerformanceObligationThresholdValidator() {
        return new PerformanceObligationThresholdValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationThresholdLabelLengthRule(86400),
                        new PerformanceObligationThresholdAllowedCategoryRule(new ArrayList<>(List.of("adaptive"))),
                        new PerformanceObligationThresholdRequiredLabelRule("performance obligation threshold needs this field"),
                        new PerformanceObligationThresholdCodeLengthRule(1000))));
    }
}
