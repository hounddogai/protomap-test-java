package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionPreferenceRules {
    private PlanVersionPreferenceRules() {}

    public static PlanVersionPreferenceValidator defaultPlanVersionPreferenceValidator() {
        return new PlanVersionPreferenceValidator(
                new ArrayList<>(List.of(
                        new PlanVersionPreferenceBatchSizeRangeRule(3600, 86400),
                        new PlanVersionPreferenceFxRateRangeRule(5.7, 1714.7),
                        new PlanVersionPreferenceSequenceRangeRule(16, 80),
                        new PlanVersionPreferenceCodePrefixRule("REF"))));
    }
}
