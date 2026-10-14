package com.acme.finance.closeops.reconciliation.rollup;

public final class DefaultReconciliationSnapshots {
    private DefaultReconciliationSnapshots() {}

    /** Starts a default reconciliation snapshot in status created. */
    public static DefaultReconciliationSnapshot newDefaultReconciliationSnapshot(String code, String title) {
        return new DefaultReconciliationSnapshot(
                code,
                title,
                0.0,
                "",
                0.0,
                0.0,
                "",
                0.0,
                0,
                0.0,
                DefaultReconciliationSnapshotStatus.CREATED);
    }
}
