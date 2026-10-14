package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationExceptionWorkflows {
    private ReconciliationExceptionWorkflows() {}

    public static ReconciliationExceptionCoordinator newReconciliationExceptionCoordinator(ReconciliationExceptionStore store, Clock clock) {
        return new ReconciliationExceptionCoordinator(
                store,
                ReconciliationExceptionRules.defaultReconciliationExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
