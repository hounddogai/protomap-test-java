package com.acme.finance.credit.covenant.template;

public final class ScheduledCovenantEntries {
    private ScheduledCovenantEntries() {}

    /** Starts a scheduled covenant entry in status proposed. */
    public static ScheduledCovenantEntry newScheduledCovenantEntry(String code, String title) {
        return new ScheduledCovenantEntry(
                code,
                title,
                false,
                false,
                "",
                0.0,
                0.0,
                "",
                0,
                ScheduledCovenantEntryStatus.PROPOSED);
    }
}
