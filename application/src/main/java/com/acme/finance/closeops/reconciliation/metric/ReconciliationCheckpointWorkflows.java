package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationCheckpointWorkflows {
    private ReconciliationCheckpointWorkflows() {}

    public static ReconciliationCheckpointWorkflow newReconciliationCheckpointWorkflow(ReconciliationCheckpointStore store, Clock clock) {
        return new ReconciliationCheckpointWorkflow(
                store,
                ReconciliationCheckpointRules.defaultReconciliationCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
