package com.acme.finance.taxops.filing.adjustment;

public final class FilingVariances {
    private FilingVariances() {}

    /** Starts a filing variance in status new. */
    public static FilingVariance newFilingVariance(String code, String title) {
        return new FilingVariance(code, title, "", 0, "", "", 0.0, 0, FilingVarianceStatus.NEW);
    }
}
