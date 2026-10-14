package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.List;

public final class AllocationProfileRules {
    private AllocationProfileRules() {}

    public static AllocationProfileValidator defaultAllocationProfileValidator() {
        return new AllocationProfileValidator(
                new ArrayList<>(List.of(
                        new AllocationProfileRequiredTitleRule("allocation profile needs a value"),
                        new AllocationProfileTitleLengthRule(1000),
                        new AllocationProfileDurationMinutesRangeRule(80, 80))));
    }
}
