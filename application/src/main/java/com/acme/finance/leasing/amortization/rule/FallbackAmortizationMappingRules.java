package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public final class FallbackAmortizationMappingRules {
    private FallbackAmortizationMappingRules() {}

    public static FallbackAmortizationMappingValidator defaultFallbackAmortizationMappingValidator() {
        return new FallbackAmortizationMappingValidator(
                new ArrayList<>(List.of(
                        new FallbackAmortizationMappingRequiredCodeRule("fallback amortization mapping needs this field"),
                        new FallbackAmortizationMappingLabelLengthRule(64),
                        new FallbackAmortizationMappingRequiredLabelRule("fallback amortization mapping needs an entry"),
                        new FallbackAmortizationMappingEndsAtRangeRule(255, 1000))));
    }
}
