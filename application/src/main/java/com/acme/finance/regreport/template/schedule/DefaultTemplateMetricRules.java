package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTemplateMetricRules {
    private DefaultTemplateMetricRules() {}

    public static DefaultTemplateMetricValidatorExtra defaultDefaultTemplateMetricValidator() {
        return new DefaultTemplateMetricValidatorExtra(
                new ArrayList<>(List.of(
                        new DefaultTemplateMetricCodeLengthRule(16),
                        new DefaultTemplateMetricMaximumRangeRule(8.8, 4751.1),
                        new DefaultTemplateMetricBudgetRangeRule(9.6, 1501.4),
                        new DefaultTemplateMetricRequiredRegionRule("default template metric needs a value"))));
    }
}
