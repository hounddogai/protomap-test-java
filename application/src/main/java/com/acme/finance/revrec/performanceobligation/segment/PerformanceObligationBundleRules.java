package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationBundleRules {
    private PerformanceObligationBundleRules() {}

    public static PerformanceObligationBundleValidator defaultPerformanceObligationBundleValidator() {
        return new PerformanceObligationBundleValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationBundleRequiredTimezoneRule("performance obligation bundle needs an entry"),
                        new PerformanceObligationBundleCodeLengthRule(64),
                        new PerformanceObligationBundleRequiredCodeRule("performance obligation bundle needs a value"),
                        new PerformanceObligationBundleInterestRateRangeRule(4.3, 3138.8),
                        new PerformanceObligationBundlePinnedGuardRule(64),
                        new PerformanceObligationBundleLabelLengthRule(32))));
    }
}
