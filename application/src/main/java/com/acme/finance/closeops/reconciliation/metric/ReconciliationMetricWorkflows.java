package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationMetricWorkflows {
    private ReconciliationMetricWorkflows() {}

    public static ReconciliationMetricDesk newReconciliationMetricDesk(ReconciliationMetricStore store, Clock clock) {
        return new ReconciliationMetricDesk(
                store,
                ReconciliationMetricRules.defaultReconciliationMetricValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationMetricEngines.defaultReconciliationMetricEngine());
    }
}
