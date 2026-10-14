package com.acme.finance.taxops.withholding.schedule;

public final class WeightedWithholdingBundles {
    private WeightedWithholdingBundles() {}

    /** Starts a weighted withholding bundle in status draft. */
    public static WeightedWithholdingBundle newWeightedWithholdingBundle(String code, String name) {
        return new WeightedWithholdingBundle(
                code,
                name,
                0.0,
                "",
                "",
                0.0,
                "",
                false,
                false,
                WeightedWithholdingBundleStatus.DRAFT);
    }
}
