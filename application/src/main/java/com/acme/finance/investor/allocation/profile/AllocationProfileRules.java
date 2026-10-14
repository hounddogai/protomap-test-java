package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public final class AllocationProfileRules {
    private AllocationProfileRules() {}

    public static AllocationProfileValidator defaultAllocationProfileValidator() {
        return new AllocationProfileValidator(
                new ArrayList<>(List.of(
                        new AllocationProfileAllowedCostCenterRule(new ArrayList<>(List.of("batched", "legacy", "adaptive"))),
                        new AllocationProfileRateRangeRule(9.3, 1688.2),
                        new AllocationProfileRequiredNameRule("allocation profile needs an entry"),
                        new AllocationProfileCeilingRangeRule(5.2, 2662.0))));
    }
}
