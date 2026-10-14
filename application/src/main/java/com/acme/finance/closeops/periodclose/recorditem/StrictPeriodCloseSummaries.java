package com.acme.finance.closeops.periodclose.recorditem;

public final class StrictPeriodCloseSummaries {
    private StrictPeriodCloseSummaries() {}

    /** Starts a strict period close summary in status new. */
    public static StrictPeriodCloseSummary newStrictPeriodCloseSummary(String code, String title) {
        return new StrictPeriodCloseSummary(
                code,
                title,
                "",
                "",
                "",
                0.0,
                false,
                "",
                StrictPeriodCloseSummaryStatus.NEW);
    }
}
