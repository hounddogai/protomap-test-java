package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class ValidationMappingRules {
    private ValidationMappingRules() {}

    public static ValidationMappingValidator defaultValidationMappingValidator() {
        return new ValidationMappingValidator(
                new ArrayList<>(List.of(
                        new ValidationMappingCodeLengthRule(86400),
                        new ValidationMappingRequiredCodeRule("validation mapping needs this field"),
                        new ValidationMappingBudgetRangeRule(8.7, 4180.2),
                        new ValidationMappingLabelLengthRule(1000),
                        new ValidationMappingRequiredLabelRule("validation mapping needs a value"))));
    }
}
