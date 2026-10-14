package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientReconciliationPreferenceWorkflows {
    private LenientReconciliationPreferenceWorkflows() {}

    public static LenientReconciliationPreferenceDesk newLenientReconciliationPreferenceDesk(LenientReconciliationPreferenceStore store, Clock clock, Registry flags) {
        return new LenientReconciliationPreferenceDesk(
                store,
                LenientReconciliationPreferenceRules.defaultLenientReconciliationPreferenceValidator(),
                clock,
                new ArrayList<>(),
                LenientReconciliationPreferenceEngines.defaultLenientReconciliationPreferenceEngine(flags));
    }
}
