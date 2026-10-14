package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;

public final class ValidationSegmentRules {
    private ValidationSegmentRules() {}

    public static ValidationSegmentValidator defaultValidationSegmentValidator() {
        return new ValidationSegmentValidator(
                new ArrayList<>(List.of(
                        new ValidationSegmentWeightRangeRule(0.1, 2869.7),
                        new ValidationSegmentCodeLengthRule(64),
                        new ValidationSegmentActiveGuardRule(4.3),
                        new ValidationSegmentRequiredCategoryRule("validation segment needs this field"),
                        new ValidationSegmentTitleLengthRule(1000))));
    }
}
