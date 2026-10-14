package com.acme.finance.closeops.reconciliation.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationScheduleWorkflows {
    private ReconciliationScheduleWorkflows() {}

    public static ReconciliationScheduleDesk newReconciliationScheduleDesk(ReconciliationScheduleStore store, Clock clock) {
        return new ReconciliationScheduleDesk(
                store,
                ReconciliationScheduleRules.defaultReconciliationScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}
