package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public final class RegionalValidationTargetRules {
    private RegionalValidationTargetRules() {}

    public static RegionalValidationTargetValidator defaultRegionalValidationTargetValidator() {
        return new RegionalValidationTargetValidator(
                new ArrayList<>(List.of(
                        new RegionalValidationTargetRequiredCodeRule("regional validation target needs an entry"),
                        new RegionalValidationTargetDurationMinutesRangeRule(80, 255),
                        new RegionalValidationTargetLocaleLengthRule(80),
                        new RegionalValidationTargetActiveGuardRule(64),
                        new RegionalValidationTargetAllowedNameRule(new ArrayList<>(List.of("fallback", "seasonal", "primary"))))));
    }
}
