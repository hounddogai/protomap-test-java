package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientReconciliationSummaryWorkflows {
    private LenientReconciliationSummaryWorkflows() {}

    public static LenientReconciliationSummaryDesk newLenientReconciliationSummaryDesk(LenientReconciliationSummaryStore store, Clock clock, Registry flags) {
        return new LenientReconciliationSummaryDesk(
                store,
                LenientReconciliationSummaryRules.defaultLenientReconciliationSummaryValidator(),
                clock,
                new ArrayList<>(),
                LenientReconciliationSummaryEngines.defaultLenientReconciliationSummaryEngine(flags));
    }
}
