package com.acme.finance.closeops.accrual.manifest;

public final class AccrualEntries {
    private AccrualEntries() {}

    /** Starts a accrual entry in status requested. */
    public static AccrualEntry newAccrualEntry(String code, String title) {
        return new AccrualEntry(code, title, 0.0, 0, 0.0, 0, "", false, 0, "", 0.0, AccrualEntryStatus.REQUESTED);
    }
}
