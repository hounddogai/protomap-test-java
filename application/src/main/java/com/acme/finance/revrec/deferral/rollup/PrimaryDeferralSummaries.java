package com.acme.finance.revrec.deferral.rollup;

public final class PrimaryDeferralSummaries {
    private PrimaryDeferralSummaries() {}

    /** Starts a primary deferral summary in status idle. */
    public static PrimaryDeferralSummary newPrimaryDeferralSummary(String code, String label) {
        return new PrimaryDeferralSummary(
                code,
                label,
                0.0,
                0.0,
                0.0,
                0,
                false,
                "",
                0.0,
                0,
                PrimaryDeferralSummaryStatus.IDLE);
    }
}
