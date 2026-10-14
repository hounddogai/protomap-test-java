package com.acme.finance.leasing.renewal.summary;

public final class RenewalSummaries {
    private RenewalSummaries() {}

    /** Starts a renewal summary in status draft. */
    public static RenewalSummary newRenewalSummary(String code, String name) {
        return new RenewalSummary(code, name, 0, 0, 0, 0.0, 0.0, 0, RenewalSummaryStatus.DRAFT);
    }
}
