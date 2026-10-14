package com.acme.finance.closeops.accrual.assignment;

public final class AccrualRecords {
    private AccrualRecords() {}

    /** Starts a accrual record in status open. */
    public static AccrualRecord newAccrualRecord(String code, String title) {
        return new AccrualRecord(code, title, 0, 0.0, 0, 0.0, "", 0, AccrualRecordStatus.OPEN);
    }
}
