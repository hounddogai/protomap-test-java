package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class TieredPerformanceObligationExceptionRules {
    private TieredPerformanceObligationExceptionRules() {}

    public static TieredPerformanceObligationExceptionValidator defaultTieredPerformanceObligationExceptionValidator() {
        return new TieredPerformanceObligationExceptionValidator(
                new ArrayList<>(List.of(
                        new TieredPerformanceObligationExceptionRequiredLocaleRule(
                                "tiered performance obligation exception needs this field"),
                        new TieredPerformanceObligationExceptionAllowedCodeRule(new ArrayList<>(List.of("regional"))),
                        new TieredPerformanceObligationExceptionCapacityRangeRule(80, 1000),
                        new TieredPerformanceObligationExceptionChannelLengthRule(64),
                        new TieredPerformanceObligationExceptionDurationMinutesRangeRule(64, 120),
                        new TieredPerformanceObligationExceptionInterestRateRangeRule(2.4, 2066.0))));
    }
}
