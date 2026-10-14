package com.acme.finance.fpna.scenario.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioEstimateRules {
    private ScenarioEstimateRules() {}

    public static ScenarioEstimateValidator defaultScenarioEstimateValidator() {
        return new ScenarioEstimateValidator(
                new ArrayList<>(List.of(
                        new ScenarioEstimateCeilingRangeRule(9.1, 3410.5),
                        new ScenarioEstimateCountryLengthRule(32),
                        new ScenarioEstimateRequiredNameRule("scenario estimate needs a value"))));
    }
}
