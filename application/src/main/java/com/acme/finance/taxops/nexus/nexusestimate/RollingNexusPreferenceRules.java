package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.List;

public final class RollingNexusPreferenceRules {
    private RollingNexusPreferenceRules() {}

    public static RollingNexusPreferenceValidator defaultRollingNexusPreferenceValidator() {
        return new RollingNexusPreferenceValidator(
                new ArrayList<>(List.of(
                        new RollingNexusPreferenceAllowedEntityCodeRule(new ArrayList<>(List.of("global"))),
                        new RollingNexusPreferenceLabelLengthRule(120),
                        new RollingNexusPreferenceRequiredLedgerCodeRule("rolling nexus preference needs an entry"),
                        new RollingNexusPreferenceWindowDaysRangeRule(32, 255))));
    }
}
