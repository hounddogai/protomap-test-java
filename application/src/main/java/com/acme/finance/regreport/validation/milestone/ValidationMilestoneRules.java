package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class ValidationMilestoneRules {
    private ValidationMilestoneRules() {}

    public static ValidationMilestoneValidator defaultValidationMilestoneValidator() {
        return new ValidationMilestoneValidator(
                new ArrayList<>(List.of(
                        new ValidationMilestoneAllowedExternalRefRule(new ArrayList<>()),
                        new ValidationMilestoneRequiredCodeRule("validation milestone needs a value"),
                        new ValidationMilestoneInterestRateRangeRule(7.3, 4471.2),
                        new ValidationMilestoneValueDateRangeRule(16, 64),
                        new ValidationMilestoneRequiredNameRule("validation milestone needs a value"))));
    }
}
