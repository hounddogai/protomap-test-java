package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyReconciliationVarianceWorkflows {
    private LegacyReconciliationVarianceWorkflows() {}

    public static LegacyReconciliationVarianceManager newLegacyReconciliationVarianceManager(LegacyReconciliationVarianceStore store, Clock clock) {
        return new LegacyReconciliationVarianceManager(
                store,
                LegacyReconciliationVarianceRules.defaultLegacyReconciliationVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}
