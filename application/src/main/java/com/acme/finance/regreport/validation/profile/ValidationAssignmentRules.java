package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;

public final class ValidationAssignmentRules {
    private ValidationAssignmentRules() {}

    public static ValidationAssignmentValidator defaultValidationAssignmentValidator() {
        return new ValidationAssignmentValidator(
                new ArrayList<>(List.of(
                        new ValidationAssignmentNameLengthRule(80),
                        new ValidationAssignmentRequiredEntityCodeRule("validation assignment needs this field"),
                        new ValidationAssignmentRequiredNameRule("validation assignment needs a value"),
                        new ValidationAssignmentCodePrefixRule("ACM"),
                        new ValidationAssignmentExpiresAtRangeRule(32, 120))));
    }
}
