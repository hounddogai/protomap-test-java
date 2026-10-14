package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachTemplateRules {
    private PolicyBreachTemplateRules() {}

    public static PolicyBreachTemplateValidator defaultPolicyBreachTemplateValidator() {
        return new PolicyBreachTemplateValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachTemplateRequiredTimezoneRule("policy breach template needs a value"),
                        new PolicyBreachTemplateCreatedAtRangeRule(64, 255),
                        new PolicyBreachTemplateCodeLengthRule(1000),
                        new PolicyBreachTemplateLabelLengthRule(120),
                        new PolicyBreachTemplateAllowedCodeRule(new ArrayList<>(List.of("weighted"))))));
    }
}
