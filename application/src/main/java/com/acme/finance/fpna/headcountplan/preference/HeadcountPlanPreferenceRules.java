package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanPreferenceRules {
    private HeadcountPlanPreferenceRules() {}

    public static HeadcountPlanPreferenceValidator defaultHeadcountPlanPreferenceValidator() {
        return new HeadcountPlanPreferenceValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanPreferenceCeilingRangeRule(0.5, 4312.6),
                        new HeadcountPlanPreferenceAllowedCodeRule(new ArrayList<>(List.of("adaptive", "regional", "manual"))),
                        new HeadcountPlanPreferenceRequiredLabelRule("headcount plan preference needs a value"),
                        new HeadcountPlanPreferenceCodeLengthRule(80),
                        new HeadcountPlanPreferenceCodePrefixRule("X"),
                        new HeadcountPlanPreferenceRequiredChecksumRule("headcount plan preference needs this field"))));
    }
}
