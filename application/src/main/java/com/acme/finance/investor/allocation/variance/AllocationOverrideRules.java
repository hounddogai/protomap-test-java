package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class AllocationOverrideRules {
    private AllocationOverrideRules() {}

    public static AllocationOverrideValidator defaultAllocationOverrideValidator() {
        return new AllocationOverrideValidator(
                new ArrayList<>(List.of(
                        new AllocationOverrideDurationMinutesRangeRule(64, 1000),
                        new AllocationOverrideCreatedAtRangeRule(120, 255),
                        new AllocationOverrideCodePrefixRule("X"),
                        new AllocationOverrideRequiredCodeRule("allocation override needs this field"))));
    }
}
