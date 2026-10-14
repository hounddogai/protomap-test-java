package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public final class TemplateCycleRules {
    private TemplateCycleRules() {}

    public static TemplateCycleValidator defaultTemplateCycleValidator() {
        return new TemplateCycleValidator(
                new ArrayList<>(List.of(
                        new TemplateCycleTitleLengthRule(32),
                        new TemplateCycleRequiredTimezoneRule("template cycle needs this field"),
                        new TemplateCycleAllowedTitleRule(new ArrayList<>(List.of("fallback"))),
                        new TemplateCycleTimezoneLengthRule(64),
                        new TemplateCyclePriorityRangeRule(80, 255),
                        new TemplateCycleRequiredTitleRule("template cycle needs this field"))));
    }
}
