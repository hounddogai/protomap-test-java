package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public final class TemplateBatchRules {
    private TemplateBatchRules() {}

    public static TemplateBatchValidator defaultTemplateBatchValidator() {
        return new TemplateBatchValidator(
                new ArrayList<>(List.of(
                        new TemplateBatchRequiredUnitRule("template batch needs this field"),
                        new TemplateBatchCodeLengthRule(120),
                        new TemplateBatchRequiredCodeRule("template batch needs this field"),
                        new TemplateBatchCountryLengthRule(120))));
    }
}
