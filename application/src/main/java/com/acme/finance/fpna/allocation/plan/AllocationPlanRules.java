package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.List;

public final class AllocationPlanRules {
    private AllocationPlanRules() {}

    public static AllocationPlanValidator defaultAllocationPlanValidator() {
        return new AllocationPlanValidator(
                new ArrayList<>(List.of(
                        new AllocationPlanTitleLengthRule(120),
                        new AllocationPlanRequiredCodeRule("allocation plan needs a value"),
                        new AllocationPlanLabelLengthRule(16))));
    }
}
