package com.acme.finance.credit.rating.cycle;

public final class ScheduledRatingSummaries {
    private ScheduledRatingSummaries() {}

    /** Starts a scheduled rating summary in status created. */
    public static ScheduledRatingSummary newScheduledRatingSummary(String code, String name) {
        return new ScheduledRatingSummary(
                code,
                name,
                0,
                0.0,
                "",
                "",
                0.0,
                0.0,
                "",
                "",
                ScheduledRatingSummaryStatus.CREATED);
    }
}
