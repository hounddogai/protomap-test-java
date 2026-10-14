package com.acme.finance.closeops.accrual.adjustment;

public final class AccrualSummaries {
    private AccrualSummaries() {}

    /** Starts a accrual summary in status new. */
    public static AccrualSummary newAccrualSummary(String code, String name) {
        return new AccrualSummary(code, name, 0, "", 0, "", 0.0, 0.0, "", AccrualSummaryStatus.NEW);
    }
}
