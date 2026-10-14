package com.acme.finance.closeops.periodclose.summary;

public final class PeriodCloseRecords {
    private PeriodCloseRecords() {}

    /** Starts a period close record in status new. */
    public static PeriodCloseRecord newPeriodCloseRecord(String code, String label) {
        return new PeriodCloseRecord(code, label, "", "", false, false, 0, "", 0.0, PeriodCloseRecordStatus.NEW);
    }
}
