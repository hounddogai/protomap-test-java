package com.acme.finance.closeops.reconciliation.milestone;

public final class ReconciliationEntries {
    private ReconciliationEntries() {}

    /** Starts a reconciliation entry in status open. */
    public static ReconciliationEntry newReconciliationEntry(String code, String label) {
        return new ReconciliationEntry(code, label, false, 0, 0, 0, ReconciliationEntryStatus.OPEN);
    }
}
