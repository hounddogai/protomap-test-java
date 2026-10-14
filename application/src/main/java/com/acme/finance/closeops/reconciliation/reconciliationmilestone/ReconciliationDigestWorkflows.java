package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationDigestWorkflows {
    private ReconciliationDigestWorkflows() {}

    public static ReconciliationDigestCoordinator newReconciliationDigestCoordinator(ReconciliationDigestStore store, Clock clock) {
        return new ReconciliationDigestCoordinator(
                store,
                ReconciliationDigestRules.defaultReconciliationDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
