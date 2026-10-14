package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.List;

public final class RegionalValidationVarianceRules {
    private RegionalValidationVarianceRules() {}

    public static RegionalValidationVarianceValidator defaultRegionalValidationVarianceValidator() {
        return new RegionalValidationVarianceValidator(
                new ArrayList<>(List.of(
                        new RegionalValidationVarianceRequiredNameRule("regional validation variance needs this field"),
                        new RegionalValidationVarianceRequiredContactEmailRule("regional validation variance needs an entry"),
                        new RegionalValidationVarianceNameLengthRule(16),
                        new RegionalValidationVarianceFloorValueRangeRule(2.3, 3822.2))));
    }
}
