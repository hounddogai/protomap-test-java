package com.acme.finance.investor.allocation.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class AllocationAdjustmentRules {
    private AllocationAdjustmentRules() {}

    public static AllocationAdjustmentValidator defaultAllocationAdjustmentValidator() {
        return new AllocationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new AllocationAdjustmentRequiredLabelRule("allocation adjustment needs this field"),
                        new AllocationAdjustmentApprovedGuardRule(0.3),
                        new AllocationAdjustmentRequiredNotesRule("allocation adjustment needs this field"),
                        new AllocationAdjustmentAllowedRegionRule(new ArrayList<>(List.of("pending", "scheduled"))))));
    }
}
