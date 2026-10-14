package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientReconciliationRuleWorkflows {
    private LenientReconciliationRuleWorkflows() {}

    public static LenientReconciliationRuleCoordinator newLenientReconciliationRuleCoordinator(LenientReconciliationRuleStore store, Clock clock) {
        return new LenientReconciliationRuleCoordinator(
                store,
                LenientReconciliationRuleRules.defaultLenientReconciliationRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
