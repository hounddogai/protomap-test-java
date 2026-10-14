package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPerformanceObligationGroupRules {
    private FallbackPerformanceObligationGroupRules() {}

    public static FallbackPerformanceObligationGroupValidator defaultFallbackPerformanceObligationGroupValidator() {
        return new FallbackPerformanceObligationGroupValidator(
                new ArrayList<>(List.of(
                        new FallbackPerformanceObligationGroupRequiredTitleRule(
                                "fallback performance obligation group needs this field"),
                        new FallbackPerformanceObligationGroupUnitLengthRule(32),
                        new FallbackPerformanceObligationGroupQuantityRangeRule(120, 86400),
                        new FallbackPerformanceObligationGroupRequiredDescriptionRule(
                                "fallback performance obligation group needs an entry"),
                        new FallbackPerformanceObligationGroupDescriptionLengthRule(16),
                        new FallbackPerformanceObligationGroupCodePrefixRule("Q"))));
    }
}
