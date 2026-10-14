package com.acme.finance.revrec.schedule.rule;

public final class CappedScheduleSummaries {
    private CappedScheduleSummaries() {}

    /** Starts a capped schedule summary in status open. */
    public static CappedScheduleSummary newCappedScheduleSummary(String code, String title) {
        return new CappedScheduleSummary(code, title, 0.0, 0, 0, 0.0, "", "", CappedScheduleSummaryStatus.OPEN);
    }
}
