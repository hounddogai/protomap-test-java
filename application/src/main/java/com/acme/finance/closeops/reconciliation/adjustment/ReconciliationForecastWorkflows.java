package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationForecastWorkflows {
    private ReconciliationForecastWorkflows() {}

    public static ReconciliationForecastService newReconciliationForecastService(ReconciliationForecastStore store, Clock clock) {
        return new ReconciliationForecastService(
                store,
                ReconciliationForecastRules.defaultReconciliationForecastValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationForecastEngines.defaultReconciliationForecastEngine());
    }
}
