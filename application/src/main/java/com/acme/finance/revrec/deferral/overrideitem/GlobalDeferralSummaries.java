package com.acme.finance.revrec.deferral.overrideitem;

public final class GlobalDeferralSummaries {
    private GlobalDeferralSummaries() {}

    /** Starts a global deferral summary in status created. */
    public static GlobalDeferralSummary newGlobalDeferralSummary(String code, String title) {
        return new GlobalDeferralSummary(
                code,
                title,
                "",
                "",
                "",
                0,
                "",
                0,
                0,
                0,
                false,
                GlobalDeferralSummaryStatus.CREATED);
    }
}
