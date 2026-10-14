package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public final class WeightedAmortizationOverrideRules {
    private WeightedAmortizationOverrideRules() {}

    public static WeightedAmortizationOverrideValidator defaultWeightedAmortizationOverrideValidator() {
        return new WeightedAmortizationOverrideValidator(
                new ArrayList<>(List.of(
                        new WeightedAmortizationOverrideCodePrefixRule("OPS"),
                        new WeightedAmortizationOverrideRequiredLabelRule("weighted amortization override needs an entry"),
                        new WeightedAmortizationOverrideLabelLengthRule(86400),
                        new WeightedAmortizationOverrideCodeLengthRule(120))));
    }
}
