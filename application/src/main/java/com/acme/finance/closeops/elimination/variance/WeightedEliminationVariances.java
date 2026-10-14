package com.acme.finance.closeops.elimination.variance;

public final class WeightedEliminationVariances {
    private WeightedEliminationVariances() {}

    /** Starts a weighted elimination variance in status new. */
    public static WeightedEliminationVariance newWeightedEliminationVariance(String code, String label) {
        return new WeightedEliminationVariance(code, label, 0.0, 0.0, 0.0, 0, WeightedEliminationVarianceStatus.NEW);
    }
}
