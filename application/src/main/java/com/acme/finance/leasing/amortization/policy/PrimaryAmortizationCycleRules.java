package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryAmortizationCycleRules {
    private PrimaryAmortizationCycleRules() {}

    public static PrimaryAmortizationCycleValidator defaultPrimaryAmortizationCycleValidator() {
        return new PrimaryAmortizationCycleValidator(
                new ArrayList<>(List.of(
                        new PrimaryAmortizationCycleFxRateRangeRule(5.8, 280.0),
                        new PrimaryAmortizationCycleTitleLengthRule(3600),
                        new PrimaryAmortizationCycleRequiredCodeRule("primary amortization cycle needs a value"),
                        new PrimaryAmortizationCycleCodePrefixRule("Q"),
                        new PrimaryAmortizationCycleRequiredTitleRule("primary amortization cycle needs this field"))));
    }
}
