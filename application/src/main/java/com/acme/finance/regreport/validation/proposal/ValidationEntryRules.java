package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ValidationEntryRules {
    private ValidationEntryRules() {}

    public static ValidationEntryValidator defaultValidationEntryValidator() {
        return new ValidationEntryValidator(
                new ArrayList<>(List.of(
                        new ValidationEntryAllowedCodeRule(new ArrayList<>(List.of("fallback", "tiered", "legacy"))),
                        new ValidationEntryRequiredChannelRule("validation entry needs a value"),
                        new ValidationEntryRequiredLabelRule("validation entry needs this field"))));
    }
}
