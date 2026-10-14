package com.acme.finance.closeops.periodclose.summary;

public final class PeriodCloseSummaries {
    private PeriodCloseSummaries() {}

    /** Starts a period close summary in status new. */
    public static PeriodCloseSummary newPeriodCloseSummary(String code, String title) {
        return new PeriodCloseSummary(code, title, "", 0, 0.0, "", "", "", "", "", PeriodCloseSummaryStatus.NEW);
    }
}
