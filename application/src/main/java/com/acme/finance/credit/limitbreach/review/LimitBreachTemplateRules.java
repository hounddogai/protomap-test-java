package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachTemplateRules {
    private LimitBreachTemplateRules() {}

    public static LimitBreachTemplateValidator defaultLimitBreachTemplateValidator() {
        return new LimitBreachTemplateValidator(
                new ArrayList<>(List.of(
                        new LimitBreachTemplateRequiredLabelRule("limit breach template needs an entry"),
                        new LimitBreachTemplateCeilingRangeRule(7.3, 4094.1),
                        new LimitBreachTemplateLabelLengthRule(32),
                        new LimitBreachTemplateCreatedAtRangeRule(32, 80),
                        new LimitBreachTemplateVersionRangeRule(80, 255))));
    }
}
