package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioAssignmentRules {
    private ScenarioAssignmentRules() {}

    public static ScenarioAssignmentValidator defaultScenarioAssignmentValidator() {
        return new ScenarioAssignmentValidator(
                new ArrayList<>(List.of(
                        new ScenarioAssignmentNameLengthRule(3600),
                        new ScenarioAssignmentRateRangeRule(2.0, 1923.4),
                        new ScenarioAssignmentRequiredNameRule("scenario assignment needs this field"),
                        new ScenarioAssignmentCostRangeRule(5.5, 2136.6))));
    }
}
