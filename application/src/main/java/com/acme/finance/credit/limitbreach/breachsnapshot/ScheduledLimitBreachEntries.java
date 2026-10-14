package com.acme.finance.credit.limitbreach.breachsnapshot;

public final class ScheduledLimitBreachEntries {
    private ScheduledLimitBreachEntries() {}

    /** Starts a scheduled limit breach entry in status new. */
    public static ScheduledLimitBreachEntry newScheduledLimitBreachEntry(String code, String title) {
        return new ScheduledLimitBreachEntry(code, title, 0, "", "", 0, "", 0.0, ScheduledLimitBreachEntryStatus.NEW);
    }
}
