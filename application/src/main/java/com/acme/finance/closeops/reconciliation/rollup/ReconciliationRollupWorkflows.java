package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationRollupWorkflows {
    private ReconciliationRollupWorkflows() {}

    public static ReconciliationRollupDesk newReconciliationRollupDesk(ReconciliationRollupStore store, Clock clock) {
        return new ReconciliationRollupDesk(
                store,
                ReconciliationRollupRules.defaultReconciliationRollupValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationRollupEngines.defaultReconciliationRollupEngine());
    }
}
