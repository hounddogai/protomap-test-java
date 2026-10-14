package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationGroupWorkflows {
    private ReconciliationGroupWorkflows() {}

    public static ReconciliationGroupManager newReconciliationGroupManager(ReconciliationGroupStore store, Clock clock) {
        return new ReconciliationGroupManager(
                store,
                ReconciliationGroupRules.defaultReconciliationGroupValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationGroupEngines.defaultReconciliationGroupEngine());
    }
}
