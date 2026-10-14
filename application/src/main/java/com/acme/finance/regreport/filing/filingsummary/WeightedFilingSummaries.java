package com.acme.finance.regreport.filing.filingsummary;

public final class WeightedFilingSummaries {
    private WeightedFilingSummaries() {}

    /** Starts a weighted filing summary in status open. */
    public static WeightedFilingSummary newWeightedFilingSummary(String code, String title) {
        return new WeightedFilingSummary(code, title, "", "", 0, WeightedFilingSummaryStatus.OPEN);
    }
}
