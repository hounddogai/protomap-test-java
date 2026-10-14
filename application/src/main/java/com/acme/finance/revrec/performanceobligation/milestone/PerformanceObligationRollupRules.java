package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationRollupRules {
    private PerformanceObligationRollupRules() {}

    public static PerformanceObligationRollupValidator defaultPerformanceObligationRollupValidator() {
        return new PerformanceObligationRollupValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationRollupCapacityRangeRule(64, 1000),
                        new PerformanceObligationRollupContactEmailLengthRule(86400),
                        new PerformanceObligationRollupCodeLengthRule(255),
                        new PerformanceObligationRollupRequiredUnitRule("performance obligation rollup needs this field"),
                        new PerformanceObligationRollupUnitLengthRule(64))));
    }
}
