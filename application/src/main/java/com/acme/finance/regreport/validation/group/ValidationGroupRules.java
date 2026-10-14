package com.acme.finance.regreport.validation.group;

import java.util.ArrayList;
import java.util.List;

public final class ValidationGroupRules {
    private ValidationGroupRules() {}

    public static ValidationGroupValidator defaultValidationGroupValidator() {
        return new ValidationGroupValidator(
                new ArrayList<>(List.of(
                        new ValidationGroupCodeLengthRule(3600),
                        new ValidationGroupRequiredCodeRule("validation group needs a value"),
                        new ValidationGroupNameLengthRule(3600),
                        new ValidationGroupCodePrefixRule("REF"),
                        new ValidationGroupAllowedCodeRule(new ArrayList<>(List.of("fallback", "manual"))),
                        new ValidationGroupRequiredNameRule("validation group needs a value"))));
    }
}
