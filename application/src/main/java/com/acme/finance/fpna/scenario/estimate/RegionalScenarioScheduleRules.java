package com.acme.finance.fpna.scenario.estimate;

import java.util.ArrayList;
import java.util.List;

public final class RegionalScenarioScheduleRules {
    private RegionalScenarioScheduleRules() {}

    public static RegionalScenarioScheduleValidator defaultRegionalScenarioScheduleValidator() {
        return new RegionalScenarioScheduleValidator(
                new ArrayList<>(List.of(
                        new RegionalScenarioScheduleLabelLengthRule(16),
                        new RegionalScenarioScheduleRatioRangeRule(0.8, 3208.0),
                        new RegionalScenarioScheduleCategoryLengthRule(80))));
    }
}
