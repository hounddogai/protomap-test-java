package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class BatchedReconciliationSnapshotRules {
    private BatchedReconciliationSnapshotRules() {}

    public static BatchedReconciliationSnapshotValidator defaultBatchedReconciliationSnapshotValidator() {
        return new BatchedReconciliationSnapshotValidator(
                new ArrayList<>(List.of(
                        new BatchedReconciliationSnapshotCodeLengthRule(80),
                        new BatchedReconciliationSnapshotRequiredNotesRule("batched reconciliation snapshot needs this field"),
                        new BatchedReconciliationSnapshotThresholdRangeRule(3.1, 4235.5),
                        new BatchedReconciliationSnapshotCodePrefixRule("ACM"))));
    }
}
