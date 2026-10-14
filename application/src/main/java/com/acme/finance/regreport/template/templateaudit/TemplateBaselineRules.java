package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public final class TemplateBaselineRules {
    private TemplateBaselineRules() {}

    public static TemplateBaselineValidator defaultTemplateBaselineValidator() {
        return new TemplateBaselineValidator(
                new ArrayList<>(List.of(
                        new TemplateBaselineCreatedAtRangeRule(64, 64),
                        new TemplateBaselineInterestRateRangeRule(9.2, 2532.2),
                        new TemplateBaselineAllowedLabelRule(new ArrayList<>(List.of("tiered", "lenient"))),
                        new TemplateBaselineRequiredCodeRule("template baseline needs an entry"))));
    }
}
