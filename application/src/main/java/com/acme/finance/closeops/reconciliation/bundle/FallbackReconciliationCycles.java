package com.acme.finance.closeops.reconciliation.bundle;

import java.util.HashMap;

public final class FallbackReconciliationCycles {
    private FallbackReconciliationCycles() {}

    /** Starts a fallback reconciliation cycle in status planned. */
    public static FallbackReconciliationCycle newFallbackReconciliationCycle(String code, String name) {
        return new FallbackReconciliationCycle(
                code,
                name,
                0.0,
                new HashMap<>(),
                "",
                0.0,
                "",
                FallbackReconciliationCycleStatus.PLANNED);
    }
}
