package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;

public final class ValidationProfileRules {
    private ValidationProfileRules() {}

    public static ValidationProfileValidator defaultValidationProfileValidator() {
        return new ValidationProfileValidator(
                new ArrayList<>(List.of(
                        new ValidationProfileRatioRangeRule(4.7, 991.5),
                        new ValidationProfileSourceLengthRule(86400),
                        new ValidationProfileAmountRangeRule(9.7, 198.0),
                        new ValidationProfileRequiredChannelRule("validation profile needs an entry"),
                        new ValidationProfileCodePrefixRule("REF"))));
    }
}
