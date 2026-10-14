package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public final class TemplateMetricRules {
    private TemplateMetricRules() {}

    public static TemplateMetricValidator defaultTemplateMetricValidator() {
        return new TemplateMetricValidator(
                new ArrayList<>(List.of(
                        new TemplateMetricRequiredDescriptionRule("template metric needs this field"),
                        new TemplateMetricDescriptionLengthRule(120),
                        new TemplateMetricAllowedTimezoneRule(new ArrayList<>(List.of("weighted", "manual"))))));
    }
}
