package com.acme.finance.closeops.accrual.summary;

public final class StrictAccrualSummaries {
    private StrictAccrualSummaries() {}

    /** Starts a strict accrual summary in status idle. */
    public static StrictAccrualSummary newStrictAccrualSummary(String code, String title) {
        return new StrictAccrualSummary(code, title, false, false, 0.0, "", "", 0, StrictAccrualSummaryStatus.IDLE);
    }
}
