package com.acme.finance.revrec.schedule.summary;

public final class ScheduleSummaries {
    private ScheduleSummaries() {}

    /** Starts a schedule summary in status created. */
    public static ScheduleSummary newScheduleSummary(String code, String name) {
        return new ScheduleSummary(code, name, 0, "", "", "", 0, 0, "", "", false, ScheduleSummaryStatus.CREATED);
    }
}
