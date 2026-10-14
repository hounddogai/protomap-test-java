package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationCycleWorkflows {
    private ReconciliationCycleWorkflows() {}

    public static ReconciliationCycleCoordinator newReconciliationCycleCoordinator(ReconciliationCycleStore store, Clock clock) {
        return new ReconciliationCycleCoordinator(
                store,
                ReconciliationCycleRules.defaultReconciliationCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
