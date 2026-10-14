package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public final class ValidationReviewRules {
    private ValidationReviewRules() {}

    public static ValidationReviewValidator defaultValidationReviewValidator() {
        return new ValidationReviewValidator(
                new ArrayList<>(List.of(
                        new ValidationReviewRequiredSegmentRule("validation review needs an entry"),
                        new ValidationReviewCodeLengthRule(3600),
                        new ValidationReviewRequiredCodeRule("validation review needs a value"))));
    }
}
