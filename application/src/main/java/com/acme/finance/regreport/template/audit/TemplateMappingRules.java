package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public final class TemplateMappingRules {
    private TemplateMappingRules() {}

    public static TemplateMappingValidator defaultTemplateMappingValidator() {
        return new TemplateMappingValidator(
                new ArrayList<>(List.of(
                        new TemplateMappingGlAccountLengthRule(64),
                        new TemplateMappingRequiredUnitRule("template mapping needs a value"),
                        new TemplateMappingQuantityRangeRule(255, 86400),
                        new TemplateMappingAllowedUnitRule(new ArrayList<>(List.of("capped", "strict"))))));
    }
}
