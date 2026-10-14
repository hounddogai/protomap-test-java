package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public final class WeightedScenarioCycleRules {
    private WeightedScenarioCycleRules() {}

    public static WeightedScenarioCycleValidator defaultWeightedScenarioCycleValidator() {
        return new WeightedScenarioCycleValidator(
                new ArrayList<>(List.of(
                        new WeightedScenarioCycleLabelLengthRule(86400),
                        new WeightedScenarioCycleCodeLengthRule(120),
                        new WeightedScenarioCycleRequiredCodeRule("weighted scenario cycle needs an entry"),
                        new WeightedScenarioCycleApprovedGuardRule(64),
                        new WeightedScenarioCycleAllowedCodeRule(new ArrayList<>()))));
    }
}
