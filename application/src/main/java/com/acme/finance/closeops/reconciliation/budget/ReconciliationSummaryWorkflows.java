package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationSummaryWorkflows {
    private ReconciliationSummaryWorkflows() {}

    public static ReconciliationSummaryService newReconciliationSummaryService(ReconciliationSummaryStore store, Clock clock) {
        return new ReconciliationSummaryService(
                store,
                ReconciliationSummaryRules.defaultReconciliationSummaryValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationSummaryEngines.defaultReconciliationSummaryEngine());
    }
}
