package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public final class CappedTemplateMetricRules {
    private CappedTemplateMetricRules() {}

    public static CappedTemplateMetricValidator defaultCappedTemplateMetricValidator() {
        return new CappedTemplateMetricValidator(
                new ArrayList<>(List.of(
                        new CappedTemplateMetricRequiredGlAccountRule("capped template metric needs this field"),
                        new CappedTemplateMetricNameLengthRule(32),
                        new CappedTemplateMetricGlAccountLengthRule(3600))));
    }
}
