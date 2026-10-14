package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledValidationMappingRules {
    private ScheduledValidationMappingRules() {}

    public static ScheduledValidationMappingValidator defaultScheduledValidationMappingValidator() {
        return new ScheduledValidationMappingValidator(
                new ArrayList<>(List.of(
                        new ScheduledValidationMappingValueDateRangeRule(32, 64),
                        new ScheduledValidationMappingGraceDaysRangeRule(16, 80),
                        new ScheduledValidationMappingRequiredCodeRule("scheduled validation mapping needs this field"))));
    }
}
