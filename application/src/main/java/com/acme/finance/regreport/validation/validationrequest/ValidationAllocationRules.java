package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.List;

public final class ValidationAllocationRules {
    private ValidationAllocationRules() {}

    public static ValidationAllocationValidator defaultValidationAllocationValidator() {
        return new ValidationAllocationValidator(
                new ArrayList<>(List.of(
                        new ValidationAllocationRequiredLocaleRule("validation allocation needs a value"),
                        new ValidationAllocationAmountRangeRule(2.4, 2876.1),
                        new ValidationAllocationCodePrefixRule("X"))));
    }
}
