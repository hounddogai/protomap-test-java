package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReconciliationBatchWorkflows {
    private ReconciliationBatchWorkflows() {}

    public static ReconciliationBatchService newReconciliationBatchService(ReconciliationBatchStore store, Clock clock, Registry flags) {
        return new ReconciliationBatchService(
                store,
                ReconciliationBatchRules.defaultReconciliationBatchValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationBatchEngines.defaultReconciliationBatchEngine(flags));
    }
}
