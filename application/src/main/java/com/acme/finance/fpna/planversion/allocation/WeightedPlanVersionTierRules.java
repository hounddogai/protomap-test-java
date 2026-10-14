package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPlanVersionTierRules {
    private WeightedPlanVersionTierRules() {}

    public static WeightedPlanVersionTierValidator defaultWeightedPlanVersionTierValidator() {
        return new WeightedPlanVersionTierValidator(
                new ArrayList<>(List.of(
                        new WeightedPlanVersionTierRequiredCodeRule("weighted plan version tier needs an entry"),
                        new WeightedPlanVersionTierRequiredCountryRule("weighted plan version tier needs this field"),
                        new WeightedPlanVersionTierAttemptsRangeRule(80, 80),
                        new WeightedPlanVersionTierAllowedCodeRule(new ArrayList<>(List.of("scheduled"))),
                        new WeightedPlanVersionTierCountryLengthRule(1000))));
    }
}
