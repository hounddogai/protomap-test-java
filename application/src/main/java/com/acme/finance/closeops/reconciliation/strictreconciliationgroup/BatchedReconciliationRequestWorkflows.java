package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedReconciliationRequestWorkflows {
    private BatchedReconciliationRequestWorkflows() {}

    public static BatchedReconciliationRequestCoordinator newBatchedReconciliationRequestCoordinator(BatchedReconciliationRequestStore store, Clock clock) {
        return new BatchedReconciliationRequestCoordinator(
                store,
                BatchedReconciliationRequestRules.defaultBatchedReconciliationRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
