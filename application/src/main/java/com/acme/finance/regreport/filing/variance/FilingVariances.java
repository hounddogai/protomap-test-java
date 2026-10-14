package com.acme.finance.regreport.filing.variance;

public final class FilingVariances {
    private FilingVariances() {}

    /** Starts a filing variance in status proposed. */
    public static FilingVariance newFilingVariance(String code, String name) {
        return new FilingVariance(code, name, 0, "", false, 0, 0, 0.0, 0, FilingVarianceStatus.PROPOSED);
    }
}
