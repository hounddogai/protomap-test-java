package com.acme.finance.leasing.amortization.exception;

public final class LenientAmortizationSummaries {
    private LenientAmortizationSummaries() {}

    /** Starts a lenient amortization summary in status idle. */
    public static LenientAmortizationSummary newLenientAmortizationSummary(String code, String title) {
        return new LenientAmortizationSummary(code, title, 0.0, 0.0, 0, LenientAmortizationSummaryStatus.IDLE);
    }
}
