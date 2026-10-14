package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public final class GlobalExposureMappingRules {
    private GlobalExposureMappingRules() {}

    public static GlobalExposureMappingValidator defaultGlobalExposureMappingValidator() {
        return new GlobalExposureMappingValidator(
                new ArrayList<>(List.of(
                        new GlobalExposureMappingNameLengthRule(255),
                        new GlobalExposureMappingArchivedGuardRule(6.5),
                        new GlobalExposureMappingRequiredCodeRule("global exposure mapping needs an entry"),
                        new GlobalExposureMappingCapacityRangeRule(32, 1000))));
    }
}
