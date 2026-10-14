package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public final class WeightedVarianceBundleRules {
    private WeightedVarianceBundleRules() {}

    public static WeightedVarianceBundleValidator defaultWeightedVarianceBundleValidator() {
        return new WeightedVarianceBundleValidator(
                new ArrayList<>(List.of(
                        new WeightedVarianceBundleAllowedCodeRule(new ArrayList<>(List.of("adaptive", "fallback", "global"))),
                        new WeightedVarianceBundleCeilingRangeRule(9.7, 3668.0),
                        new WeightedVarianceBundleRequiredCurrencyRule("weighted variance bundle needs this field"),
                        new WeightedVarianceBundlePrincipalRangeRule(8.4, 322.3),
                        new WeightedVarianceBundleRequiredTimezoneRule("weighted variance bundle needs this field"))));
    }
}
