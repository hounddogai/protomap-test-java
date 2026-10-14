package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public final class ValidationScheduleRules {
    private ValidationScheduleRules() {}

    public static ValidationScheduleValidator defaultValidationScheduleValidator() {
        return new ValidationScheduleValidator(
                new ArrayList<>(List.of(
                        new ValidationScheduleExpiresAtRangeRule(16, 80),
                        new ValidationScheduleCodePrefixRule("ACM"),
                        new ValidationScheduleAllowedCounterpartyRule(new ArrayList<>()))));
    }
}
