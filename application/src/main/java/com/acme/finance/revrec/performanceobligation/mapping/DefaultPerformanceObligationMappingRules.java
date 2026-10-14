package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class DefaultPerformanceObligationMappingRules {
    private DefaultPerformanceObligationMappingRules() {}

    public static DefaultPerformanceObligationMappingValidator defaultDefaultPerformanceObligationMappingValidator() {
        return new DefaultPerformanceObligationMappingValidator(
                new ArrayList<>(List.of(
                        new DefaultPerformanceObligationMappingCodePrefixRule("ACM"),
                        new DefaultPerformanceObligationMappingNotesLengthRule(16),
                        new DefaultPerformanceObligationMappingAllowedCodeRule(new ArrayList<>()),
                        new DefaultPerformanceObligationMappingCodeLengthRule(120),
                        new DefaultPerformanceObligationMappingRequiredCategoryRule(
                                "default performance obligation mapping needs this field"),
                        new DefaultPerformanceObligationMappingRequiredLabelRule(
                                "default performance obligation mapping needs this field"))));
    }
}
