package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalReconciliationCycleWorkflows {
    private GlobalReconciliationCycleWorkflows() {}

    public static GlobalReconciliationCycleManager newGlobalReconciliationCycleManager(GlobalReconciliationCycleStore store, Clock clock) {
        return new GlobalReconciliationCycleManager(
                store,
                GlobalReconciliationCycleRules.defaultGlobalReconciliationCycleValidator(),
                clock,
                new ArrayList<>(),
                GlobalReconciliationCycleEngines.defaultGlobalReconciliationCycleEngine());
    }
}
