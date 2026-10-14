package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public final class BatchedAllocationSnapshotRules {
    private BatchedAllocationSnapshotRules() {}

    public static BatchedAllocationSnapshotValidator defaultBatchedAllocationSnapshotValidator() {
        return new BatchedAllocationSnapshotValidator(
                new ArrayList<>(List.of(
                        new BatchedAllocationSnapshotPinnedGuardRule(7.2),
                        new BatchedAllocationSnapshotAllowedTitleRule(new ArrayList<>()),
                        new BatchedAllocationSnapshotTitleLengthRule(32))));
    }
}
