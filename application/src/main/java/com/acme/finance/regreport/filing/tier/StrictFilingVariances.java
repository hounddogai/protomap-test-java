package com.acme.finance.regreport.filing.tier;

public final class StrictFilingVariances {
    private StrictFilingVariances() {}

    /** Starts a strict filing variance in status open. */
    public static StrictFilingVariance newStrictFilingVariance(String code, String name) {
        return new StrictFilingVariance(code, name, 0, "", 0, 0.0, 0, 0.0, StrictFilingVarianceStatus.OPEN);
    }
}
