package com.acme.finance.closeops.journal.schedule;

public final class SeasonalJournalSchedules {
    private SeasonalJournalSchedules() {}

    /** Starts a seasonal journal schedule in status planned. */
    public static SeasonalJournalSchedule newSeasonalJournalSchedule(String code, String name) {
        return new SeasonalJournalSchedule(
                code,
                name,
                0.0,
                false,
                0.0,
                "",
                0,
                0,
                0,
                0,
                SeasonalJournalScheduleStatus.PLANNED);
    }
}
