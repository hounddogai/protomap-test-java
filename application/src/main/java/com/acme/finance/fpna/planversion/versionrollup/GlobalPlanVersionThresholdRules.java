package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPlanVersionThresholdRules {
    private GlobalPlanVersionThresholdRules() {}

    public static GlobalPlanVersionThresholdValidator defaultGlobalPlanVersionThresholdValidator() {
        return new GlobalPlanVersionThresholdValidator(
                new ArrayList<>(List.of(
                        new GlobalPlanVersionThresholdAmountRangeRule(0.8, 449.9),
                        new GlobalPlanVersionThresholdTimezoneLengthRule(32),
                        new GlobalPlanVersionThresholdCreatedAtRangeRule(255, 1000),
                        new GlobalPlanVersionThresholdAllowedTitleRule(new ArrayList<>()),
                        new GlobalPlanVersionThresholdAttemptsRangeRule(32, 80))));
    }
}
