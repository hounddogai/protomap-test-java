package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class RollingNexusMappingRules {
    private RollingNexusMappingRules() {}

    public static RollingNexusMappingValidator defaultRollingNexusMappingValidator() {
        return new RollingNexusMappingValidator(
                new ArrayList<>(List.of(
                        new RollingNexusMappingAllowedEntityCodeRule(new ArrayList<>()),
                        new RollingNexusMappingRequiredLocaleRule("rolling nexus mapping needs this field"),
                        new RollingNexusMappingUnitLengthRule(86400),
                        new RollingNexusMappingCodePrefixRule("X"),
                        new RollingNexusMappingCodeLengthRule(255),
                        new RollingNexusMappingRequiredCodeRule("rolling nexus mapping needs this field"))));
    }
}
