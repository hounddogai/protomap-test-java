package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReconciliationBaselineWorkflows {
    private ReconciliationBaselineWorkflows() {}

    public static ReconciliationBaselineManager newReconciliationBaselineManager(ReconciliationBaselineStore store, Clock clock, Registry flags) {
        return new ReconciliationBaselineManager(
                store,
                ReconciliationBaselineRules.defaultReconciliationBaselineValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationBaselineEngines.defaultReconciliationBaselineEngine(flags));
    }
}
