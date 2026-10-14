package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationRollupRules {
    private AmortizationRollupRules() {}

    public static AmortizationRollupValidator defaultAmortizationRollupValidator() {
        return new AmortizationRollupValidator(
                new ArrayList<>(List.of(
                        new AmortizationRollupCodePrefixRule("OPS"),
                        new AmortizationRollupAllowedCodeRule(new ArrayList<>(List.of("default", "fallback"))),
                        new AmortizationRollupRequiredCodeRule("amortization rollup needs an entry"),
                        new AmortizationRollupRateRangeRule(3.3, 3977.3))));
    }
}
