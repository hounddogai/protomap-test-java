package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioScheduleRules {
    private ScenarioScheduleRules() {}

    public static ScenarioScheduleValidator defaultScenarioScheduleValidator() {
        return new ScenarioScheduleValidator(
                new ArrayList<>(List.of(
                        new ScenarioScheduleCodeLengthRule(255),
                        new ScenarioScheduleRequiredCodeRule("scenario schedule needs this field"),
                        new ScenarioScheduleNotesLengthRule(120),
                        new ScenarioScheduleCodePrefixRule("X"),
                        new ScenarioScheduleRequiredCategoryRule("scenario schedule needs a value"),
                        new ScenarioScheduleRequiredTitleRule("scenario schedule needs this field"))));
    }
}
