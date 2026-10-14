package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ValidationClaimRules {
    private ValidationClaimRules() {}

    public static ValidationClaimValidator defaultValidationClaimValidator() {
        return new ValidationClaimValidator(
                new ArrayList<>(List.of(
                        new ValidationClaimVersionRangeRule(32, 3600),
                        new ValidationClaimRequiredCountryRule("validation claim needs an entry"),
                        new ValidationClaimRequiredCodeRule("validation claim needs this field"),
                        new ValidationClaimRequiredLabelRule("validation claim needs a value"),
                        new ValidationClaimRequiredReviewerRule("validation claim needs a value"),
                        new ValidationClaimCodeLengthRule(1000))));
    }
}
