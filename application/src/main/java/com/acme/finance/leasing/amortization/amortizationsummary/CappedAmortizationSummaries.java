package com.acme.finance.leasing.amortization.amortizationsummary;

public final class CappedAmortizationSummaries {
    private CappedAmortizationSummaries() {}

    /** Starts a capped amortization summary in status created. */
    public static CappedAmortizationSummary newCappedAmortizationSummary(String code, String title) {
        return new CappedAmortizationSummary(
                code,
                title,
                "",
                0,
                "",
                "",
                0.0,
                "",
                0,
                "",
                "",
                CappedAmortizationSummaryStatus.CREATED);
    }
}
