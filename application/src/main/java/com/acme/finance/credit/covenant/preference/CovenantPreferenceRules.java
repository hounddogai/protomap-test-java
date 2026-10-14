package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public final class CovenantPreferenceRules {
    private CovenantPreferenceRules() {}

    public static CovenantPreferenceValidator defaultCovenantPreferenceValidator() {
        return new CovenantPreferenceValidator(
                new ArrayList<>(List.of(
                        new CovenantPreferenceLabelLengthRule(80),
                        new CovenantPreferenceRequiredRegionRule("covenant preference needs this field"),
                        new CovenantPreferenceAllowedContactEmailRule(new ArrayList<>(List.of("primary", "global", "rolling"))))));
    }
}
