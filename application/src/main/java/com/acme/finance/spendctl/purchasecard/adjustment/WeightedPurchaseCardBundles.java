package com.acme.finance.spendctl.purchasecard.adjustment;

public final class WeightedPurchaseCardBundles {
    private WeightedPurchaseCardBundles() {}

    /** Starts a weighted purchase card bundle in status planned. */
    public static WeightedPurchaseCardBundle newWeightedPurchaseCardBundle(String code, String label) {
        return new WeightedPurchaseCardBundle(
                code,
                label,
                0.0,
                0.0,
                0.0,
                "",
                false,
                0,
                "",
                0.0,
                WeightedPurchaseCardBundleStatus.PLANNED);
    }
}
