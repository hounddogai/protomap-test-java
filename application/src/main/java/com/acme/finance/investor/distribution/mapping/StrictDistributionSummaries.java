package com.acme.finance.investor.distribution.mapping;

public final class StrictDistributionSummaries {
    private StrictDistributionSummaries() {}

    /** Starts a strict distribution summary in status proposed. */
    public static StrictDistributionSummary newStrictDistributionSummary(String code, String label) {
        return new StrictDistributionSummary(
                code,
                label,
                0.0,
                0,
                "",
                0.0,
                "",
                StrictDistributionSummaryStatus.PROPOSED);
    }
}
