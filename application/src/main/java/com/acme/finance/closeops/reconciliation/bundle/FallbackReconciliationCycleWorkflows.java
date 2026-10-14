package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackReconciliationCycleWorkflows {
    private FallbackReconciliationCycleWorkflows() {}

    public static FallbackReconciliationCycleCoordinator newFallbackReconciliationCycleCoordinator(FallbackReconciliationCycleStore store, Clock clock) {
        return new FallbackReconciliationCycleCoordinator(
                store,
                FallbackReconciliationCycleRules.defaultFallbackReconciliationCycleValidator(),
                clock,
                new ArrayList<>(),
                FallbackReconciliationCycleEngines.defaultFallbackReconciliationCycleEngine());
    }
}
