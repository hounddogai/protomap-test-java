package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public final class TemplateScheduleRules {
    private TemplateScheduleRules() {}

    public static TemplateScheduleValidator defaultTemplateScheduleValidator() {
        return new TemplateScheduleValidator(
                new ArrayList<>(List.of(
                        new TemplateScheduleCodeLengthRule(64),
                        new TemplateScheduleAllowedCodeRule(new ArrayList<>(List.of("legacy"))),
                        new TemplateScheduleRequiredTitleRule("template schedule needs a value"))));
    }
}
