package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachMappingRules {
    private WeightedPolicyBreachMappingRules() {}

    public static WeightedPolicyBreachMappingValidator defaultWeightedPolicyBreachMappingValidator() {
        return new WeightedPolicyBreachMappingValidator(
                new ArrayList<>(List.of(
                        new WeightedPolicyBreachMappingLabelLengthRule(16),
                        new WeightedPolicyBreachMappingCodePrefixRule("OPS"),
                        new WeightedPolicyBreachMappingRequiredLabelRule("weighted policy breach mapping needs an entry"),
                        new WeightedPolicyBreachMappingMinimumRangeRule(2.0, 2983.6))));
    }
}
