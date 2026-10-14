package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReconciliationScoreWorkflows {
    private ReconciliationScoreWorkflows() {}

    public static ReconciliationScoreCoordinator newReconciliationScoreCoordinator(ReconciliationScoreStore store, Clock clock, Registry flags) {
        return new ReconciliationScoreCoordinator(
                store,
                ReconciliationScoreRules.defaultReconciliationScoreValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationScoreEngines.defaultReconciliationScoreEngine(flags));
    }
}
