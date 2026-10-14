package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public final class VarianceMetricRules {
    private VarianceMetricRules() {}

    public static VarianceMetricValidator defaultVarianceMetricValidator() {
        return new VarianceMetricValidator(
                new ArrayList<>(List.of(
                        new VarianceMetricRequiredGlAccountRule("variance metric needs this field"),
                        new VarianceMetricCodePrefixRule("ACM"),
                        new VarianceMetricEntityCodeLengthRule(16),
                        new VarianceMetricLabelLengthRule(32),
                        new VarianceMetricMinimumRangeRule(0.8, 3625.4))));
    }
}
