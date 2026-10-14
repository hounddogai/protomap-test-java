package com.acme.finance.regreport.statutoryreturn.returndraft;

public final class RollingStatutoryReturnSummaries {
    private RollingStatutoryReturnSummaries() {}

    /** Starts a rolling statutory return summary in status proposed. */
    public static RollingStatutoryReturnSummary newRollingStatutoryReturnSummary(String code, String name) {
        return new RollingStatutoryReturnSummary(
                code,
                name,
                0.0,
                0.0,
                0.0,
                false,
                0,
                RollingStatutoryReturnSummaryStatus.PROPOSED);
    }
}
