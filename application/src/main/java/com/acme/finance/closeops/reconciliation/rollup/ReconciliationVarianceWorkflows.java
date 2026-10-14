package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReconciliationVarianceWorkflows {
    private ReconciliationVarianceWorkflows() {}

    public static ReconciliationVarianceService newReconciliationVarianceService(ReconciliationVarianceStore store, Clock clock, Registry flags) {
        return new ReconciliationVarianceService(
                store,
                ReconciliationVarianceRules.defaultReconciliationVarianceValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationVarianceEngines.defaultReconciliationVarianceEngine(flags));
    }
}
