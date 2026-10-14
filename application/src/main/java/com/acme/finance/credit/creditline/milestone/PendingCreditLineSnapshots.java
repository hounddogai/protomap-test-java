package com.acme.finance.credit.creditline.milestone;

public final class PendingCreditLineSnapshots {
    private PendingCreditLineSnapshots() {}

    /** Starts a pending credit line snapshot in status open. */
    public static PendingCreditLineSnapshot newPendingCreditLineSnapshot(String code, String name) {
        return new PendingCreditLineSnapshot(code, name, 0.0, 0, 0.0, 0, "", 0.0, PendingCreditLineSnapshotStatus.OPEN);
    }
}
