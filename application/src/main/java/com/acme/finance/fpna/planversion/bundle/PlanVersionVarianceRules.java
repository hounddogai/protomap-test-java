package com.acme.finance.fpna.planversion.bundle;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionVarianceRules {
    private PlanVersionVarianceRules() {}

    public static PlanVersionVarianceValidator defaultPlanVersionVarianceValidator() {
        return new PlanVersionVarianceValidator(
                new ArrayList<>(List.of(
                        new PlanVersionVarianceRequiredCategoryRule("plan version variance needs an entry"),
                        new PlanVersionVarianceCodePrefixRule("X"),
                        new PlanVersionVarianceCodeLengthRule(255),
                        new PlanVersionVarianceInterestRateRangeRule(9.3, 2643.3))));
    }
}
