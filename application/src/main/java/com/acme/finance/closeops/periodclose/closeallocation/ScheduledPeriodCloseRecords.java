package com.acme.finance.closeops.periodclose.closeallocation;

public final class ScheduledPeriodCloseRecords {
    private ScheduledPeriodCloseRecords() {}

    /** Starts a scheduled period close record in status proposed. */
    public static ScheduledPeriodCloseRecord newScheduledPeriodCloseRecord(String code, String label) {
        return new ScheduledPeriodCloseRecord(
                code,
                label,
                0.0,
                "",
                0.0,
                0.0,
                0,
                "",
                0,
                0,
                ScheduledPeriodCloseRecordStatus.PROPOSED);
    }
}
