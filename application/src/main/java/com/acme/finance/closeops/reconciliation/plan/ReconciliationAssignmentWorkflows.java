package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationAssignmentWorkflows {
    private ReconciliationAssignmentWorkflows() {}

    public static ReconciliationAssignmentService newReconciliationAssignmentService(ReconciliationAssignmentStore store, Clock clock) {
        return new ReconciliationAssignmentService(
                store,
                ReconciliationAssignmentRules.defaultReconciliationAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
