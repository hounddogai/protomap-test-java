package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioVarianceRules {
    private ScenarioVarianceRules() {}

    public static ScenarioVarianceValidator defaultScenarioVarianceValidator() {
        return new ScenarioVarianceValidator(
                new ArrayList<>(List.of(
                        new ScenarioVarianceWindowDaysRangeRule(80, 255),
                        new ScenarioVarianceEndsAtRangeRule(80, 120),
                        new ScenarioVarianceRequiredCodeRule("scenario variance needs a value"))));
    }
}
