package com.acme.finance.closeops.journal.score;

public final class JournalSchedules {
    private JournalSchedules() {}

    /** Starts a journal schedule in status planned. */
    public static JournalSchedule newJournalSchedule(String code, String label) {
        return new JournalSchedule(code, label, "", "", false, 0, JournalScheduleStatus.PLANNED);
    }
}
