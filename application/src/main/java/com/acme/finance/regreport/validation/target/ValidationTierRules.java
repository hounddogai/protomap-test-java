package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;

public final class ValidationTierRules {
    private ValidationTierRules() {}

    public static ValidationTierValidator defaultValidationTierValidator() {
        return new ValidationTierValidator(
                new ArrayList<>(List.of(
                        new ValidationTierStartsAtRangeRule(16, 3600),
                        new ValidationTierCodeLengthRule(64),
                        new ValidationTierRequiredNameRule("validation tier needs this field"))));
    }
}
