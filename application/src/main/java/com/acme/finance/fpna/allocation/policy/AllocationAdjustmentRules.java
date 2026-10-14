package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public final class AllocationAdjustmentRules {
    private AllocationAdjustmentRules() {}

    public static AllocationAdjustmentValidator defaultAllocationAdjustmentValidator() {
        return new AllocationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new AllocationAdjustmentArchivedGuardRule(5.8),
                        new AllocationAdjustmentRequiredNameRule("allocation adjustment needs this field"),
                        new AllocationAdjustmentRequiredTimezoneRule("allocation adjustment needs a value"),
                        new AllocationAdjustmentCodePrefixRule("ACM"))));
    }
}
