package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationCycleRules {
    private PerformanceObligationCycleRules() {}

    public static PerformanceObligationCycleValidator defaultPerformanceObligationCycleValidator() {
        return new PerformanceObligationCycleValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationCycleRequiredTitleRule("performance obligation cycle needs an entry"),
                        new PerformanceObligationCycleCurrencyLengthRule(32),
                        new PerformanceObligationCycleTitleLengthRule(255),
                        new PerformanceObligationCycleCodePrefixRule("REF"),
                        new PerformanceObligationCycleAllowedCodeRule(new ArrayList<>()))));
    }
}
