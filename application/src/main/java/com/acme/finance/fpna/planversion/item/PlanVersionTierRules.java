package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionTierRules {
    private PlanVersionTierRules() {}

    public static PlanVersionTierValidator defaultPlanVersionTierValidator() {
        return new PlanVersionTierValidator(
                new ArrayList<>(List.of(
                        new PlanVersionTierSequenceRangeRule(64, 80),
                        new PlanVersionTierRequiredRegionRule("plan version tier needs this field"),
                        new PlanVersionTierRequiredLabelRule("plan version tier needs an entry"),
                        new PlanVersionTierWindowDaysRangeRule(32, 255),
                        new PlanVersionTierCodeLengthRule(86400),
                        new PlanVersionTierRegionLengthRule(80))));
    }
}
