package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationExceptionRules {
    private PerformanceObligationExceptionRules() {}

    public static PerformanceObligationExceptionValidator defaultPerformanceObligationExceptionValidator() {
        return new PerformanceObligationExceptionValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationExceptionAllowedLabelRule(new ArrayList<>(List.of("lenient", "fallback"))),
                        new PerformanceObligationExceptionCodeLengthRule(80),
                        new PerformanceObligationExceptionValueDateRangeRule(86400, 86400))));
    }
}
