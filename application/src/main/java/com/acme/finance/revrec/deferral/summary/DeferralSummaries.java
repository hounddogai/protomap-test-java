package com.acme.finance.revrec.deferral.summary;

public final class DeferralSummaries {
    private DeferralSummaries() {}

    /** Starts a deferral summary in status idle. */
    public static DeferralSummary newDeferralSummary(String code, String label) {
        return new DeferralSummary(code, label, 0, 0.0, 0, "", false, 0.0, "", DeferralSummaryStatus.IDLE);
    }
}
