package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictReconciliationDraftWorkflows {
    private StrictReconciliationDraftWorkflows() {}

    public static StrictReconciliationDraftManager newStrictReconciliationDraftManager(StrictReconciliationDraftStore store, Clock clock) {
        return new StrictReconciliationDraftManager(
                store,
                StrictReconciliationDraftRules.defaultStrictReconciliationDraftValidator(),
                clock,
                new ArrayList<>(),
                StrictReconciliationDraftEngines.defaultStrictReconciliationDraftEngine());
    }
}
