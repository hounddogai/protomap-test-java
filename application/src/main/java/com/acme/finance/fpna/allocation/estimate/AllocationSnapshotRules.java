package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AllocationSnapshotRules {
    private AllocationSnapshotRules() {}

    public static AllocationSnapshotValidator defaultAllocationSnapshotValidator() {
        return new AllocationSnapshotValidator(
                new ArrayList<>(List.of(
                        new AllocationSnapshotTitleLengthRule(1000),
                        new AllocationSnapshotRequiredCodeRule("allocation snapshot needs this field"),
                        new AllocationSnapshotCodePrefixRule("ACM"),
                        new AllocationSnapshotLocaleLengthRule(16),
                        new AllocationSnapshotCapacityRangeRule(120, 3600))));
    }
}
