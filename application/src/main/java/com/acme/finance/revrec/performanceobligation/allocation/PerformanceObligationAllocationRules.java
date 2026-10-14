package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationAllocationRules {
    private PerformanceObligationAllocationRules() {}

    public static PerformanceObligationAllocationValidator defaultPerformanceObligationAllocationValidator() {
        return new PerformanceObligationAllocationValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationAllocationCostRangeRule(6.8, 4386.7),
                        new PerformanceObligationAllocationWindowDaysRangeRule(255, 1000),
                        new PerformanceObligationAllocationCodePrefixRule("ACM"))));
    }
}
