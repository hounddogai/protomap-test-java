package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public final class TemplatePolicyRules {
    private TemplatePolicyRules() {}

    public static TemplatePolicyValidator defaultTemplatePolicyValidator() {
        return new TemplatePolicyValidator(
                new ArrayList<>(List.of(
                        new TemplatePolicyLimitRangeRule(120, 3600),
                        new TemplatePolicyRequiredNameRule("template policy needs this field"),
                        new TemplatePolicyRequiredCodeRule("template policy needs an entry"))));
    }
}
