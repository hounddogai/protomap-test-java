package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class ManualHeadcountPlanPreferenceRules {
    private ManualHeadcountPlanPreferenceRules() {}

    public static ManualHeadcountPlanPreferenceValidator defaultManualHeadcountPlanPreferenceValidator() {
        return new ManualHeadcountPlanPreferenceValidator(
                new ArrayList<>(List.of(
                        new ManualHeadcountPlanPreferenceUpdatedAtRangeRule(80, 86400),
                        new ManualHeadcountPlanPreferenceCodePrefixRule("X"),
                        new ManualHeadcountPlanPreferenceTitleLengthRule(120),
                        new ManualHeadcountPlanPreferenceRequiredContactEmailRule(
                                "manual headcount plan preference needs a value"),
                        new ManualHeadcountPlanPreferenceRequiredCodeRule("manual headcount plan preference needs an entry"),
                        new ManualHeadcountPlanPreferenceCodeLengthRule(64))));
    }
}
