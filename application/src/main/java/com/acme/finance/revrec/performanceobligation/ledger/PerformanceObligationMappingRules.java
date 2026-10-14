package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationMappingRules {
    private PerformanceObligationMappingRules() {}

    public static PerformanceObligationMappingValidator defaultPerformanceObligationMappingValidator() {
        return new PerformanceObligationMappingValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationMappingAllowedRegionRule(
                                new ArrayList<>(List.of("weighted", "strict", "adaptive"))),
                        new PerformanceObligationMappingCodeLengthRule(255),
                        new PerformanceObligationMappingEntityCodeLengthRule(16),
                        new PerformanceObligationMappingCodePrefixRule("Q"),
                        new PerformanceObligationMappingRequiredUnitRule("performance obligation mapping needs a value"))));
    }
}
