package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionGroupRules {
    private PlanVersionGroupRules() {}

    public static PlanVersionGroupValidator defaultPlanVersionGroupValidator() {
        return new PlanVersionGroupValidator(
                new ArrayList<>(List.of(
                        new PlanVersionGroupCodeLengthRule(16),
                        new PlanVersionGroupPrincipalRangeRule(4.2, 2155.7),
                        new PlanVersionGroupRatioRangeRule(5.0, 2071.4))));
    }
}
