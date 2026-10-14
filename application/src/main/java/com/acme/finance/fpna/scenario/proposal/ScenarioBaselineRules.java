package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioBaselineRules {
    private ScenarioBaselineRules() {}

    public static ScenarioBaselineValidator defaultScenarioBaselineValidator() {
        return new ScenarioBaselineValidator(
                new ArrayList<>(List.of(
                        new ScenarioBaselineApprovedGuardRule(64),
                        new ScenarioBaselineAttemptsRangeRule(32, 1000),
                        new ScenarioBaselineRequiredNameRule("scenario baseline needs this field"))));
    }
}
