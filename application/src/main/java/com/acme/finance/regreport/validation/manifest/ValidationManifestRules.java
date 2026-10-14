package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ValidationManifestRules {
    private ValidationManifestRules() {}

    public static ValidationManifestValidator defaultValidationManifestValidator() {
        return new ValidationManifestValidator(
                new ArrayList<>(List.of(
                        new ValidationManifestExpiresAtRangeRule(64, 255),
                        new ValidationManifestTagsLimitRule(16, new ArrayList<>(List.of("primary", "regional", "capped"))),
                        new ValidationManifestRequiredCategoryRule("validation manifest needs an entry"))));
    }
}
