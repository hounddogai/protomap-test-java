package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPlanVersionPreferenceRules {
    private GlobalPlanVersionPreferenceRules() {}

    public static GlobalPlanVersionPreferenceValidator defaultGlobalPlanVersionPreferenceValidator() {
        return new GlobalPlanVersionPreferenceValidator(
                new ArrayList<>(List.of(
                        new GlobalPlanVersionPreferenceMaximumRangeRule(8.0, 2641.6),
                        new GlobalPlanVersionPreferenceAllowedCodeRule(new ArrayList<>(List.of("tiered", "legacy", "default"))),
                        new GlobalPlanVersionPreferenceRequiredExternalRefRule(
                                "global plan version preference needs this field"),
                        new GlobalPlanVersionPreferenceCodePrefixRule("REF"),
                        new GlobalPlanVersionPreferenceRequiredDescriptionRule("global plan version preference needs a value"),
                        new GlobalPlanVersionPreferenceRequiredCodeRule("global plan version preference needs an entry"))));
    }
}
