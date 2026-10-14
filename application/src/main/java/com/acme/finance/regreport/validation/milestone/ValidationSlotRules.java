package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class ValidationSlotRules {
    private ValidationSlotRules() {}

    public static ValidationSlotValidator defaultValidationSlotValidator() {
        return new ValidationSlotValidator(
                new ArrayList<>(List.of(
                        new ValidationSlotCodeLengthRule(3600),
                        new ValidationSlotRequiredNameRule("validation slot needs this field"),
                        new ValidationSlotCodePrefixRule("X"),
                        new ValidationSlotRequiredCodeRule("validation slot needs an entry"),
                        new ValidationSlotPrincipalRangeRule(9.0, 283.5))));
    }
}
