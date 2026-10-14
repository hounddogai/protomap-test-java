package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveHeadcountPlanCheckpointRules {
    private AdaptiveHeadcountPlanCheckpointRules() {}

    public static AdaptiveHeadcountPlanCheckpointValidator defaultAdaptiveHeadcountPlanCheckpointValidator() {
        return new AdaptiveHeadcountPlanCheckpointValidator(
                new ArrayList<>(List.of(
                        new AdaptiveHeadcountPlanCheckpointCodePrefixRule("ACM"),
                        new AdaptiveHeadcountPlanCheckpointCurrencyLengthRule(32),
                        new AdaptiveHeadcountPlanCheckpointRequiredCodeRule("adaptive headcount plan checkpoint needs a value"),
                        new AdaptiveHeadcountPlanCheckpointRequiredCurrencyRule(
                                "adaptive headcount plan checkpoint needs this field"),
                        new AdaptiveHeadcountPlanCheckpointFxRateRangeRule(1.6, 155.7),
                        new AdaptiveHeadcountPlanCheckpointAllowedCurrencyRule(new ArrayList<>()))));
    }
}
