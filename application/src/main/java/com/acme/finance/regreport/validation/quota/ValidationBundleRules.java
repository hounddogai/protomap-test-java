package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;

public final class ValidationBundleRules {
    private ValidationBundleRules() {}

    public static ValidationBundleValidator defaultValidationBundleValidator() {
        return new ValidationBundleValidator(
                new ArrayList<>(List.of(
                        new ValidationBundleRequiredTitleRule("validation bundle needs an entry"),
                        new ValidationBundleSegmentLengthRule(64),
                        new ValidationBundleArchivedGuardRule(3600),
                        new ValidationBundleCodePrefixRule("X"),
                        new ValidationBundleNameLengthRule(86400),
                        new ValidationBundleRequiredCodeRule("validation bundle needs a value"))));
    }
}
