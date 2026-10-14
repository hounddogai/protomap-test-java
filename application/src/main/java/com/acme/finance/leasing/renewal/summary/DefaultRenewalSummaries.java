package com.acme.finance.leasing.renewal.summary;

public final class DefaultRenewalSummaries {
    private DefaultRenewalSummaries() {}

    /** Starts a default renewal summary in status draft. */
    public static DefaultRenewalSummary newDefaultRenewalSummary(String code, String title) {
        return new DefaultRenewalSummary(code, title, 0.0, "", 0, 0, DefaultRenewalSummaryStatus.DRAFT);
    }
}
