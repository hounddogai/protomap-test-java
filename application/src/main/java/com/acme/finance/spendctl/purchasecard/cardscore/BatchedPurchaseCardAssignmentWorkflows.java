package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedPurchaseCardAssignmentWorkflows {
    private BatchedPurchaseCardAssignmentWorkflows() {}

    public static BatchedPurchaseCardAssignmentCoordinator newBatchedPurchaseCardAssignmentCoordinator(BatchedPurchaseCardAssignmentStore store, Clock clock) {
        return new BatchedPurchaseCardAssignmentCoordinator(
                store,
                BatchedPurchaseCardAssignmentRules.defaultBatchedPurchaseCardAssignmentValidator(),
                clock,
                new ArrayList<>(),
                BatchedPurchaseCardAssignmentEngines.defaultBatchedPurchaseCardAssignmentEngine());
    }
}
