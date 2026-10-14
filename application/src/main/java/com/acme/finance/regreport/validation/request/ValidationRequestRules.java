package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public final class ValidationRequestRules {
    private ValidationRequestRules() {}

    public static ValidationRequestValidator defaultValidationRequestValidator() {
        return new ValidationRequestValidator(
                new ArrayList<>(List.of(
                        new ValidationRequestCodeLengthRule(80),
                        new ValidationRequestRequiredTitleRule("validation request needs an entry"),
                        new ValidationRequestDescriptionLengthRule(64),
                        new ValidationRequestExposureRangeRule(8.3, 3654.9),
                        new ValidationRequestMaximumRangeRule(6.0, 1665.0))));
    }
}
