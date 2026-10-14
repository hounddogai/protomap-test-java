package com.acme.finance.credit.exposure.proposal;

public final class ExposureSummaries {
    private ExposureSummaries() {}

    /** Starts a exposure summary in status proposed. */
    public static ExposureSummary newExposureSummary(String code, String label) {
        return new ExposureSummary(code, label, 0, "", "", ExposureSummaryStatus.PROPOSED);
    }
}
