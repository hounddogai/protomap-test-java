package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationTierWorkflows {
    private ReconciliationTierWorkflows() {}

    public static ReconciliationTierDesk newReconciliationTierDesk(ReconciliationTierStore store, Clock clock) {
        return new ReconciliationTierDesk(
                store,
                ReconciliationTierRules.defaultReconciliationTierValidator(),
                clock,
                new ArrayList<>());
    }
}
