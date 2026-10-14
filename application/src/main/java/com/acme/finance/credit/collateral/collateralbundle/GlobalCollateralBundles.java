package com.acme.finance.credit.collateral.collateralbundle;

public final class GlobalCollateralBundles {
    private GlobalCollateralBundles() {}

    /** Starts a global collateral bundle in status new. */
    public static GlobalCollateralBundle newGlobalCollateralBundle(String code, String title) {
        return new GlobalCollateralBundle(code, title, 0, "", 0, "", GlobalCollateralBundleStatus.NEW);
    }
}
