package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationQuotaWorkflows {
    private ReconciliationQuotaWorkflows() {}

    public static ReconciliationQuotaService newReconciliationQuotaService(ReconciliationQuotaStore store, Clock clock) {
        return new ReconciliationQuotaService(
                store,
                ReconciliationQuotaRules.defaultReconciliationQuotaValidator(),
                clock,
                new ArrayList<>(),
                ReconciliationQuotaEngines.defaultReconciliationQuotaEngine());
    }
}
