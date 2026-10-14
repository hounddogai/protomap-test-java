package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedReconciliationSnapshotWorkflows {
    private BatchedReconciliationSnapshotWorkflows() {}

    public static BatchedReconciliationSnapshotWorkflow newBatchedReconciliationSnapshotWorkflow(BatchedReconciliationSnapshotStore store, Clock clock) {
        return new BatchedReconciliationSnapshotWorkflow(
                store,
                BatchedReconciliationSnapshotRules.defaultBatchedReconciliationSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
