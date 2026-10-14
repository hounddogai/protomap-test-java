package com.acme.finance.taxops.filing.entry;

public final class DefaultFilingVariances {
    private DefaultFilingVariances() {}

    /** Starts a default filing variance in status proposed. */
    public static DefaultFilingVariance newDefaultFilingVariance(String code, String title) {
        return new DefaultFilingVariance(
                code,
                title,
                0.0,
                0,
                0.0,
                "",
                "",
                0.0,
                0.0,
                "",
                DefaultFilingVarianceStatus.PROPOSED);
    }
}
