package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public final class WeightedValidationCheckpointRules {
    private WeightedValidationCheckpointRules() {}

    public static WeightedValidationCheckpointValidator defaultWeightedValidationCheckpointValidator() {
        return new WeightedValidationCheckpointValidator(
                new ArrayList<>(List.of(
                        new WeightedValidationCheckpointRequiredCodeRule("weighted validation checkpoint needs a value"),
                        new WeightedValidationCheckpointCodePrefixRule("ACM"),
                        new WeightedValidationCheckpointFxRateRangeRule(0.8, 2668.7),
                        new WeightedValidationCheckpointAllowedCodeRule(new ArrayList<>(List.of("rolling", "manual"))),
                        new WeightedValidationCheckpointCodeLengthRule(80))));
    }
}
