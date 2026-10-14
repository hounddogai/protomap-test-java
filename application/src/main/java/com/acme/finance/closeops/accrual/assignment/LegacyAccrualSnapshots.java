package com.acme.finance.closeops.accrual.assignment;

public final class LegacyAccrualSnapshots {
    private LegacyAccrualSnapshots() {}

    /** Starts a legacy accrual snapshot in status new. */
    public static LegacyAccrualSnapshot newLegacyAccrualSnapshot(String code, String label) {
        return new LegacyAccrualSnapshot(code, label, 0.0, "", 0.0, LegacyAccrualSnapshotStatus.NEW);
    }
}
