package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ValidationCycleRules {
    private ValidationCycleRules() {}

    public static ValidationCycleValidator defaultValidationCycleValidator() {
        return new ValidationCycleValidator(
                new ArrayList<>(List.of(
                        new ValidationCycleRequiredChecksumRule("validation cycle needs this field"),
                        new ValidationCycleRequiredTimezoneRule("validation cycle needs a value"),
                        new ValidationCycleChecksumLengthRule(120),
                        new ValidationCycleFloorValueRangeRule(5.5, 3997.4),
                        new ValidationCycleCodeLengthRule(80),
                        new ValidationCycleCodePrefixRule("ACM"))));
    }
}
