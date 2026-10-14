package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioThresholdRules {
    private ScenarioThresholdRules() {}

    public static ScenarioThresholdValidator defaultScenarioThresholdValidator() {
        return new ScenarioThresholdValidator(
                new ArrayList<>(List.of(
                        new ScenarioThresholdAllowedExternalRefRule(new ArrayList<>(List.of("capped", "manual"))),
                        new ScenarioThresholdWeightRangeRule(9.4, 4228.5),
                        new ScenarioThresholdCodeLengthRule(1000))));
    }
}
