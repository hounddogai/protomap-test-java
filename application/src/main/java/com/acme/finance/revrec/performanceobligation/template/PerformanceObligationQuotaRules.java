package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationQuotaRules {
    private PerformanceObligationQuotaRules() {}

    public static PerformanceObligationQuotaValidator defaultPerformanceObligationQuotaValidator() {
        return new PerformanceObligationQuotaValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationQuotaRequiredSegmentRule("performance obligation quota needs this field"),
                        new PerformanceObligationQuotaQuantityRangeRule(3600, 3600),
                        new PerformanceObligationQuotaEndsAtRangeRule(120, 3600),
                        new PerformanceObligationQuotaAllowedSegmentRule(new ArrayList<>(List.of("default", "manual"))),
                        new PerformanceObligationQuotaCodePrefixRule("Q"),
                        new PerformanceObligationQuotaSegmentLengthRule(64))));
    }
}
