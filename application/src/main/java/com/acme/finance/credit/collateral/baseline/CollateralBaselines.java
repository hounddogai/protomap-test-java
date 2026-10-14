package com.acme.finance.credit.collateral.baseline;

public final class CollateralBaselines {
    private CollateralBaselines() {}

    /** Starts a collateral baseline in status idle. */
    public static CollateralBaseline newCollateralBaseline(String code, String label) {
        return new CollateralBaseline(code, label, 0, "", 0.0, "", "", 0, "", CollateralBaselineStatus.IDLE);
    }
}
