package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationLedgerWorkflows {
    private ReconciliationLedgerWorkflows() {}

    public static ReconciliationLedgerManager newReconciliationLedgerManager(ReconciliationLedgerStore store, Clock clock) {
        return new ReconciliationLedgerManager(
                store,
                ReconciliationLedgerRules.defaultReconciliationLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
