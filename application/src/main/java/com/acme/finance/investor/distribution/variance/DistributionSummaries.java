package com.acme.finance.investor.distribution.variance;

public final class DistributionSummaries {
    private DistributionSummaries() {}

    /** Starts a distribution summary in status requested. */
    public static DistributionSummary newDistributionSummary(String code, String name) {
        return new DistributionSummary(code, name, "", 0, "", "", DistributionSummaryStatus.REQUESTED);
    }
}
