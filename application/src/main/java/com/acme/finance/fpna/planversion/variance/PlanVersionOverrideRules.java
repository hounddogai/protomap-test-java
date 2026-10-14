package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionOverrideRules {
    private PlanVersionOverrideRules() {}

    public static PlanVersionOverrideValidator defaultPlanVersionOverrideValidator() {
        return new PlanVersionOverrideValidator(
                new ArrayList<>(List.of(
                        new PlanVersionOverrideInterestRateRangeRule(1.4, 1543.7),
                        new PlanVersionOverrideRequiredCodeRule("plan version override needs an entry"),
                        new PlanVersionOverrideRegionLengthRule(86400))));
    }
}
