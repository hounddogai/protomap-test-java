package com.acme.finance.closeops.reconciliation.cycle;

public final class ReconciliationCycles {
    private ReconciliationCycles() {}

    /** Starts a reconciliation cycle in status draft. */
    public static ReconciliationCycle newReconciliationCycle(String code, String title) {
        return new ReconciliationCycle(code, title, "", "", 0, ReconciliationCycleStatus.DRAFT);
    }
}
