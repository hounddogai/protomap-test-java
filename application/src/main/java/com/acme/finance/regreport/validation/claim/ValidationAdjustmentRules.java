package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public final class ValidationAdjustmentRules {
    private ValidationAdjustmentRules() {}

    public static ValidationAdjustmentValidator defaultValidationAdjustmentValidator() {
        return new ValidationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ValidationAdjustmentSegmentLengthRule(32),
                        new ValidationAdjustmentCodeLengthRule(255),
                        new ValidationAdjustmentInterestRateRangeRule(4.6, 2662.5),
                        new ValidationAdjustmentVersionRangeRule(255, 1000),
                        new ValidationAdjustmentRequiredSegmentRule("validation adjustment needs a value"))));
    }
}
