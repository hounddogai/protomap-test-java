package com.acme.finance.closeops.accrual.policy;

public final class AccrualSnapshots {
    private AccrualSnapshots() {}

    /** Starts a accrual snapshot in status created. */
    public static AccrualSnapshot newAccrualSnapshot(String code, String label) {
        return new AccrualSnapshot(code, label, 0.0, 0, 0.0, 0, "", "", AccrualSnapshotStatus.CREATED);
    }
}
