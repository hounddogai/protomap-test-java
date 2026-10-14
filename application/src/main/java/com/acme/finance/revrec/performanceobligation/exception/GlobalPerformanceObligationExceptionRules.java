package com.acme.finance.revrec.performanceobligation.exception;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPerformanceObligationExceptionRules {
    private GlobalPerformanceObligationExceptionRules() {}

    public static GlobalPerformanceObligationExceptionValidator defaultGlobalPerformanceObligationExceptionValidator() {
        return new GlobalPerformanceObligationExceptionValidator(
                new ArrayList<>(List.of(
                        new GlobalPerformanceObligationExceptionCodeLengthRule(1000),
                        new GlobalPerformanceObligationExceptionAllowedCodeRule(new ArrayList<>(List.of("rolling"))),
                        new GlobalPerformanceObligationExceptionCapacityRangeRule(255, 3600),
                        new GlobalPerformanceObligationExceptionRequiredChannelRule(
                                "global performance obligation exception needs this field"),
                        new GlobalPerformanceObligationExceptionRequiredCodeRule(
                                "global performance obligation exception needs a value"))));
    }
}
