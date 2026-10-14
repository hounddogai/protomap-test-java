package com.acme.finance.credit.collateral.recorditem;

public final class CollateralThresholds {
    private CollateralThresholds() {}

    /** Starts a collateral threshold in status requested. */
    public static CollateralThreshold newCollateralThreshold(String code, String title) {
        return new CollateralThreshold(code, title, "", "", "", 0.0, CollateralThresholdStatus.REQUESTED);
    }
}
