package com.acme.finance.closeops.periodclose.recorditem;

public final class SeasonalPeriodCloseRecords {
    private SeasonalPeriodCloseRecords() {}

    /** Starts a seasonal period close record in status new. */
    public static SeasonalPeriodCloseRecord newSeasonalPeriodCloseRecord(String code, String label) {
        return new SeasonalPeriodCloseRecord(
                code,
                label,
                0.0,
                0,
                "",
                "",
                "",
                0.0,
                0,
                0.0,
                SeasonalPeriodCloseRecordStatus.NEW);
    }
}
