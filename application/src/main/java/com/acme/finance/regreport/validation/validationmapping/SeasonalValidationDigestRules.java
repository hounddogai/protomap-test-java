package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalValidationDigestRules {
    private SeasonalValidationDigestRules() {}

    public static SeasonalValidationDigestValidator defaultSeasonalValidationDigestValidator() {
        return new SeasonalValidationDigestValidator(
                new ArrayList<>(List.of(
                        new SeasonalValidationDigestAllowedRegionRule(new ArrayList<>(List.of("default"))),
                        new SeasonalValidationDigestQuantityRangeRule(32, 255),
                        new SeasonalValidationDigestOwnerIdLengthRule(1000),
                        new SeasonalValidationDigestNameLengthRule(3600),
                        new SeasonalValidationDigestRequiredCodeRule("seasonal validation digest needs a value"))));
    }
}
