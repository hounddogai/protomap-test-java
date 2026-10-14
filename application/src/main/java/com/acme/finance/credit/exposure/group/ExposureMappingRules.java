package com.acme.finance.credit.exposure.group;

import java.util.ArrayList;
import java.util.List;

public final class ExposureMappingRules {
    private ExposureMappingRules() {}

    public static ExposureMappingValidator defaultExposureMappingValidator() {
        return new ExposureMappingValidator(
                new ArrayList<>(List.of(
                        new ExposureMappingRequiredTitleRule("exposure mapping needs an entry"),
                        new ExposureMappingLocaleLengthRule(32),
                        new ExposureMappingDescriptionLengthRule(32),
                        new ExposureMappingRequiredLocaleRule("exposure mapping needs a value"))));
    }
}
