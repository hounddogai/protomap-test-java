package com.acme.finance.credit.collateral.manifest;

public final class CollateralVariances {
    private CollateralVariances() {}

    /** Starts a collateral variance in status new. */
    public static CollateralVariance newCollateralVariance(String code, String label) {
        return new CollateralVariance(code, label, 0.0, "", 0.0, 0, 0, 0.0, CollateralVarianceStatus.NEW);
    }
}
