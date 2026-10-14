package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;

public final class ValidationDigestRules {
    private ValidationDigestRules() {}

    public static ValidationDigestValidator defaultValidationDigestValidator() {
        return new ValidationDigestValidator(
                new ArrayList<>(List.of(
                        new ValidationDigestRetriesRangeRule(16, 86400),
                        new ValidationDigestCostCenterLengthRule(120),
                        new ValidationDigestStartsAtRangeRule(32, 1000),
                        new ValidationDigestCountryLengthRule(64),
                        new ValidationDigestRequiredNameRule("validation digest needs this field"))));
    }
}
