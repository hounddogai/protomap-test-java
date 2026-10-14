package com.acme.finance.credit.collateral.recorditem;

public final class CollateralBundles {
    private CollateralBundles() {}

    /** Starts a collateral bundle in status proposed. */
    public static CollateralBundle newCollateralBundle(String code, String label) {
        return new CollateralBundle(code, label, 0.0, "", "", CollateralBundleStatus.PROPOSED);
    }
}
