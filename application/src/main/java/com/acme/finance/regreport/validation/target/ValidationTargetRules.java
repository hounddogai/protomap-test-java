package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;

public final class ValidationTargetRules {
    private ValidationTargetRules() {}

    public static ValidationTargetValidator defaultValidationTargetValidator() {
        return new ValidationTargetValidator(
                new ArrayList<>(List.of(
                        new ValidationTargetLabelLengthRule(1000),
                        new ValidationTargetRequiredLabelRule("validation target needs an entry"),
                        new ValidationTargetFloorValueRangeRule(1.2, 2049.4))));
    }
}
