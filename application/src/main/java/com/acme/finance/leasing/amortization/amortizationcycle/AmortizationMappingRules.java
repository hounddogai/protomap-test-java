package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationMappingRules {
    private AmortizationMappingRules() {}

    public static AmortizationMappingValidator defaultAmortizationMappingValidator() {
        return new AmortizationMappingValidator(
                new ArrayList<>(List.of(
                        new AmortizationMappingTitleLengthRule(120),
                        new AmortizationMappingRequiredTitleRule("amortization mapping needs this field"),
                        new AmortizationMappingAllowedTitleRule(new ArrayList<>(List.of("global", "capped"))),
                        new AmortizationMappingMarginRangeRule(6.1, 3936.2))));
    }
}
