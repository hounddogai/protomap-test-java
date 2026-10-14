package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.ArrayList;
import java.util.List;

public final class DefaultScenarioScheduleRules {
    private DefaultScenarioScheduleRules() {}

    public static DefaultScenarioScheduleValidator defaultDefaultScenarioScheduleValidator() {
        return new DefaultScenarioScheduleValidator(
                new ArrayList<>(List.of(
                        new DefaultScenarioScheduleRequiredCodeRule("default scenario schedule needs a value"),
                        new DefaultScenarioScheduleRequiredSegmentRule("default scenario schedule needs a value"),
                        new DefaultScenarioScheduleRequiredNameRule("default scenario schedule needs a value"),
                        new DefaultScenarioScheduleRequiredCountryRule("default scenario schedule needs an entry"),
                        new DefaultScenarioScheduleTenorDaysRangeRule(32, 86400))));
    }
}
