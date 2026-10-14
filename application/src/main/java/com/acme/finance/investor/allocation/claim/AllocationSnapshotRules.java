package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public final class AllocationSnapshotRules {
    private AllocationSnapshotRules() {}

    public static AllocationSnapshotValidator defaultAllocationSnapshotValidator() {
        return new AllocationSnapshotValidator(
                new ArrayList<>(List.of(
                        new AllocationSnapshotNotesLengthRule(16),
                        new AllocationSnapshotCostCenterLengthRule(1000),
                        new AllocationSnapshotRequiredNotesRule("allocation snapshot needs this field"),
                        new AllocationSnapshotCodeLengthRule(32))));
    }
}
