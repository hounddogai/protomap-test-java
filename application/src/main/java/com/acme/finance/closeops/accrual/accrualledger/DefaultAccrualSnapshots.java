package com.acme.finance.closeops.accrual.accrualledger;

public final class DefaultAccrualSnapshots {
    private DefaultAccrualSnapshots() {}

    /** Starts a default accrual snapshot in status requested. */
    public static DefaultAccrualSnapshot newDefaultAccrualSnapshot(String code, String title) {
        return new DefaultAccrualSnapshot(code, title, "", 0, 0, "", DefaultAccrualSnapshotStatus.REQUESTED);
    }
}
