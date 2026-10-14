package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPerformanceObligationExceptionRules {
    private FallbackPerformanceObligationExceptionRules() {}

    public static FallbackPerformanceObligationExceptionValidator defaultFallbackPerformanceObligationExceptionValidator() {
        return new FallbackPerformanceObligationExceptionValidator(
                new ArrayList<>(List.of(
                        new FallbackPerformanceObligationExceptionTaxRateRangeRule(7.2, 371.3),
                        new FallbackPerformanceObligationExceptionCodeLengthRule(16),
                        new FallbackPerformanceObligationExceptionRequiredNameRule(
                                "fallback performance obligation exception needs an entry"),
                        new FallbackPerformanceObligationExceptionRequiredCodeRule(
                                "fallback performance obligation exception needs an entry"),
                        new FallbackPerformanceObligationExceptionPrincipalRangeRule(8.4, 4797.1))));
    }
}
