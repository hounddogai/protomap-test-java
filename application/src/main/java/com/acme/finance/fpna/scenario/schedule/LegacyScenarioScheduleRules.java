package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;

public final class LegacyScenarioScheduleRules {
    private LegacyScenarioScheduleRules() {}

    public static LegacyScenarioScheduleValidator defaultLegacyScenarioScheduleValidator() {
        return new LegacyScenarioScheduleValidator(
                new ArrayList<>(List.of(
                        new LegacyScenarioScheduleUpdatedAtRangeRule(120, 86400),
                        new LegacyScenarioScheduleRequiredPhoneRule("legacy scenario schedule needs a value"),
                        new LegacyScenarioScheduleCodePrefixRule("REF"))));
    }
}
