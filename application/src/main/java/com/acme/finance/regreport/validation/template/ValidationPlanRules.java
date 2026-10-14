package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public final class ValidationPlanRules {
    private ValidationPlanRules() {}

    public static ValidationPlanValidator defaultValidationPlanValidator() {
        return new ValidationPlanValidator(
                new ArrayList<>(List.of(
                        new ValidationPlanRequiredNameRule("validation plan needs this field"),
                        new ValidationPlanCodeLengthRule(80),
                        new ValidationPlanAllowedDescriptionRule(new ArrayList<>()),
                        new ValidationPlanNameLengthRule(1000),
                        new ValidationPlanCodePrefixRule("REF"))));
    }
}
