package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public final class GlobalReconciliationCycles {
    private GlobalReconciliationCycles() {}

    /** Starts a global reconciliation cycle in status draft. */
    public static GlobalReconciliationCycle newGlobalReconciliationCycle(String code, String name) {
        return new GlobalReconciliationCycle(code, name, 0.0, 0, 0, GlobalReconciliationCycleStatus.DRAFT);
    }
}
