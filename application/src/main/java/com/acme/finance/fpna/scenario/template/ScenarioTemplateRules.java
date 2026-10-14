package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioTemplateRules {
    private ScenarioTemplateRules() {}

    public static ScenarioTemplateValidator defaultScenarioTemplateValidator() {
        return new ScenarioTemplateValidator(
                new ArrayList<>(List.of(
                        new ScenarioTemplateAllowedNotesRule(new ArrayList<>(List.of("scheduled"))),
                        new ScenarioTemplateTitleLengthRule(120),
                        new ScenarioTemplateCodePrefixRule("OPS"),
                        new ScenarioTemplateRequiredCodeRule("scenario template needs this field"))));
    }
}
