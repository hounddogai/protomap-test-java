package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public final class GlobalAmortizationOverrideRules {
    private GlobalAmortizationOverrideRules() {}

    public static GlobalAmortizationOverrideValidator defaultGlobalAmortizationOverrideValidator() {
        return new GlobalAmortizationOverrideValidator(
                new ArrayList<>(List.of(
                        new GlobalAmortizationOverrideTaxRateRangeRule(8.7, 4141.6),
                        new GlobalAmortizationOverrideTitleLengthRule(3600),
                        new GlobalAmortizationOverrideRequiredTitleRule("global amortization override needs this field"),
                        new GlobalAmortizationOverrideGraceDaysRangeRule(16, 86400),
                        new GlobalAmortizationOverrideRequiredCodeRule("global amortization override needs a value"),
                        new GlobalAmortizationOverrideWeightRangeRule(5.7, 849.3))));
    }
}
