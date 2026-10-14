package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReconciliationClaimWorkflows {
    private ReconciliationClaimWorkflows() {}

    public static ReconciliationClaimManager newReconciliationClaimManager(ReconciliationClaimStore store, Clock clock) {
        return new ReconciliationClaimManager(
                store,
                ReconciliationClaimRules.defaultReconciliationClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
