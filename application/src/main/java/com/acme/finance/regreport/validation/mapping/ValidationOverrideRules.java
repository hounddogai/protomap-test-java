package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class ValidationOverrideRules {
    private ValidationOverrideRules() {}

    public static ValidationOverrideValidator defaultValidationOverrideValidator() {
        return new ValidationOverrideValidator(
                new ArrayList<>(List.of(
                        new ValidationOverrideBookingDateRangeRule(32, 32),
                        new ValidationOverrideRequiredCodeRule("validation override needs an entry"),
                        new ValidationOverrideAllowedCodeRule(new ArrayList<>(List.of("global", "lenient"))),
                        new ValidationOverrideQuantityRangeRule(16, 255))));
    }
}
