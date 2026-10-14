package com.acme.finance.fpna.variance.variancebundle;

public final class WeightedVarianceBundles {
    private WeightedVarianceBundles() {}

    /** Starts a weighted variance bundle in status created. */
    public static WeightedVarianceBundle newWeightedVarianceBundle(String code, String label) {
        return new WeightedVarianceBundle(
                code,
                label,
                0.0,
                "",
                "",
                0.0,
                0,
                "",
                "",
                "",
                "",
                WeightedVarianceBundleStatus.CREATED);
    }
}
