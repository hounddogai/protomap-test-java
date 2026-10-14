package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public final class TemplateRuleRules {
    private TemplateRuleRules() {}

    public static TemplateRuleValidator defaultTemplateRuleValidator() {
        return new TemplateRuleValidator(
                new ArrayList<>(List.of(
                        new TemplateRuleTagsLimitRule(16, new ArrayList<>()),
                        new TemplateRuleRequiredCodeRule("template rule needs a value"),
                        new TemplateRuleCodeLengthRule(86400))));
    }
}
