package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public final class VarianceRollupRules {
    private VarianceRollupRules() {}

    public static VarianceRollupValidator defaultVarianceRollupValidator() {
        return new VarianceRollupValidator(
                new ArrayList<>(List.of(
                        new VarianceRollupRequiredNotesRule("variance rollup needs a value"),
                        new VarianceRollupMaximumRangeRule(2.5, 4223.3),
                        new VarianceRollupAttemptsRangeRule(16, 120),
                        new VarianceRollupCodePrefixRule("ACM"),
                        new VarianceRollupAllowedCodeRule(new ArrayList<>(List.of("rolling"))))));
    }
}
