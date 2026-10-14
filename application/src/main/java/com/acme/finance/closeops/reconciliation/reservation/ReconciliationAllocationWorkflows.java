package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationAllocationWorkflows {
    private ReconciliationAllocationWorkflows() {}

    public static ReconciliationAllocationWorkflow newReconciliationAllocationWorkflow(ReconciliationAllocationStore store, Clock clock) {
        return new ReconciliationAllocationWorkflow(
                store,
                ReconciliationAllocationRules.defaultReconciliationAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
