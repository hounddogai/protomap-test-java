package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ValidationForecastRules {
    private ValidationForecastRules() {}

    public static ValidationForecastValidator defaultValidationForecastValidator() {
        return new ValidationForecastValidator(
                new ArrayList<>(List.of(
                        new ValidationForecastCodePrefixRule("Q"),
                        new ValidationForecastMarginRangeRule(9.5, 548.9),
                        new ValidationForecastCodeLengthRule(32),
                        new ValidationForecastRequiredNameRule("validation forecast needs an entry"),
                        new ValidationForecastRequiredCodeRule("validation forecast needs this field"))));
    }
}
