package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictReconciliationWindowWorkflows {
    private StrictReconciliationWindowWorkflows() {}

    public static StrictReconciliationWindowCoordinator newStrictReconciliationWindowCoordinator(StrictReconciliationWindowStore store, Clock clock, Registry flags) {
        return new StrictReconciliationWindowCoordinator(
                store,
                StrictReconciliationWindowRules.defaultStrictReconciliationWindowValidator(),
                clock,
                new ArrayList<>(),
                StrictReconciliationWindowEngines.defaultStrictReconciliationWindowEngine(flags));
    }
}
