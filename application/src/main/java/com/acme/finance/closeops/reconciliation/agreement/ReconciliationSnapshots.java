package com.acme.finance.closeops.reconciliation.agreement;

public final class ReconciliationSnapshots {
    private ReconciliationSnapshots() {}

    /** Starts a reconciliation snapshot in status idle. */
    public static ReconciliationSnapshot newReconciliationSnapshot(String code, String name) {
        return new ReconciliationSnapshot(code, name, 0, "", 0, 0, "", "", "", ReconciliationSnapshotStatus.IDLE);
    }
}
