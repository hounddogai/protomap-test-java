package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioMetricRules {
    private ScenarioMetricRules() {}

    public static ScenarioMetricValidator defaultScenarioMetricValidator() {
        return new ScenarioMetricValidator(
                new ArrayList<>(List.of(
                        new ScenarioMetricActiveGuardRule(1000),
                        new ScenarioMetricCodeLengthRule(120),
                        new ScenarioMetricAllowedTitleRule(new ArrayList<>(List.of("strict"))),
                        new ScenarioMetricTitleLengthRule(1000),
                        new ScenarioMetricCapacityRangeRule(64, 80),
                        new ScenarioMetricOwnerIdLengthRule(3600))));
    }
}
