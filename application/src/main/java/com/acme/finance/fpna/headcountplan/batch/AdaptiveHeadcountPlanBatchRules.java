package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveHeadcountPlanBatchRules {
    private AdaptiveHeadcountPlanBatchRules() {}

    public static AdaptiveHeadcountPlanBatchValidator defaultAdaptiveHeadcountPlanBatchValidator() {
        return new AdaptiveHeadcountPlanBatchValidator(
                new ArrayList<>(List.of(
                        new AdaptiveHeadcountPlanBatchCodeLengthRule(64),
                        new AdaptiveHeadcountPlanBatchRequiredLabelRule("adaptive headcount plan batch needs a value"),
                        new AdaptiveHeadcountPlanBatchRequiredCodeRule("adaptive headcount plan batch needs this field"),
                        new AdaptiveHeadcountPlanBatchAllowedLabelRule(
                                new ArrayList<>(List.of("batched", "primary", "fallback"))))));
    }
}
