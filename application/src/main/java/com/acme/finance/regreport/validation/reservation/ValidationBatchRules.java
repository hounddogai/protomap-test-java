package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ValidationBatchRules {
    private ValidationBatchRules() {}

    public static ValidationBatchValidator defaultValidationBatchValidator() {
        return new ValidationBatchValidator(
                new ArrayList<>(List.of(
                        new ValidationBatchCodePrefixRule("REF"),
                        new ValidationBatchCodeLengthRule(120),
                        new ValidationBatchScoreRangeRule(7.2, 3221.3))));
    }
}
