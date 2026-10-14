package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualReconciliationBaselineWorkflows {
    private ManualReconciliationBaselineWorkflows() {}

    public static ManualReconciliationBaselineCoordinator newManualReconciliationBaselineCoordinator(ManualReconciliationBaselineStore store, Clock clock) {
        return new ManualReconciliationBaselineCoordinator(
                store,
                ManualReconciliationBaselineRules.defaultManualReconciliationBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
