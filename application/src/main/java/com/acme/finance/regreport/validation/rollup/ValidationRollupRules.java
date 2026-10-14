package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ValidationRollupRules {
    private ValidationRollupRules() {}

    public static ValidationRollupValidator defaultValidationRollupValidator() {
        return new ValidationRollupValidator(
                new ArrayList<>(List.of(
                        new ValidationRollupAllowedCodeRule(new ArrayList<>(List.of("strict"))),
                        new ValidationRollupTenorDaysRangeRule(16, 255),
                        new ValidationRollupMarginRangeRule(1.3, 4714.5),
                        new ValidationRollupNameLengthRule(80))));
    }
}
