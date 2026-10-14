package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public final class TemplatePlanRules {
    private TemplatePlanRules() {}

    public static TemplatePlanValidator defaultTemplatePlanValidator() {
        return new TemplatePlanValidator(
                new ArrayList<>(List.of(
                        new TemplatePlanRequiredCodeRule("template plan needs a value"),
                        new TemplatePlanCodeLengthRule(16),
                        new TemplatePlanCodePrefixRule("X"),
                        new TemplatePlanTitleLengthRule(1000))));
    }
}
