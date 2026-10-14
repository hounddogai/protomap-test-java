package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionAllocationRules {
    private PlanVersionAllocationRules() {}

    public static PlanVersionAllocationValidator defaultPlanVersionAllocationValidator() {
        return new PlanVersionAllocationValidator(
                new ArrayList<>(List.of(
                        new PlanVersionAllocationRequiredCodeRule("plan version allocation needs this field"),
                        new PlanVersionAllocationCodeLengthRule(32),
                        new PlanVersionAllocationMarginRangeRule(9.6, 1081.9),
                        new PlanVersionAllocationFxRateRangeRule(0.0, 3222.9),
                        new PlanVersionAllocationRequiredSourceRule("plan version allocation needs this field"))));
    }
}
