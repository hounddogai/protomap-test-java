package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionBaselineRules {
    private PlanVersionBaselineRules() {}

    public static PlanVersionBaselineValidator defaultPlanVersionBaselineValidator() {
        return new PlanVersionBaselineValidator(
                new ArrayList<>(List.of(
                        new PlanVersionBaselineCodeLengthRule(255),
                        new PlanVersionBaselineWeightRangeRule(6.4, 2973.8),
                        new PlanVersionBaselineRequiredCodeRule("plan version baseline needs a value"),
                        new PlanVersionBaselineApprovalLimitRangeRule(2.6, 471.1))));
    }
}
