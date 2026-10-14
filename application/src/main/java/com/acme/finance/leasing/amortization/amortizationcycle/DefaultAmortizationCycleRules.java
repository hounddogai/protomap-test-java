package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.ArrayList;
import java.util.List;

public final class DefaultAmortizationCycleRules {
    private DefaultAmortizationCycleRules() {}

    public static DefaultAmortizationCycleValidator defaultDefaultAmortizationCycleValidator() {
        return new DefaultAmortizationCycleValidator(
                new ArrayList<>(List.of(
                        new DefaultAmortizationCycleNameLengthRule(80),
                        new DefaultAmortizationCycleRequiredCodeRule("default amortization cycle needs this field"),
                        new DefaultAmortizationCycleCodePrefixRule("OPS"),
                        new DefaultAmortizationCycleMinimumRangeRule(9.9, 212.3),
                        new DefaultAmortizationCycleCodeLengthRule(64))));
    }
}
