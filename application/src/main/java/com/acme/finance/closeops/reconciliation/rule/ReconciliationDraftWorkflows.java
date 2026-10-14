package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationDraftWorkflows {
    private ReconciliationDraftWorkflows() {}

    public static ReconciliationDraftWorkflow newReconciliationDraftWorkflow(ReconciliationDraftStore store, Clock clock) {
        return new ReconciliationDraftWorkflow(
                store,
                ReconciliationDraftRules.defaultReconciliationDraftValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationDraftEngines.defaultReconciliationDraftEngine());
    }
}
