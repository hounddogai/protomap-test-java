package com.acme.finance.credit.collateral.policy;

public final class TieredCollateralBaselines {
    private TieredCollateralBaselines() {}

    /** Starts a tiered collateral baseline in status requested. */
    public static TieredCollateralBaseline newTieredCollateralBaseline(String code, String label) {
        return new TieredCollateralBaseline(
                code,
                label,
                "",
                "",
                0.0,
                "",
                "",
                0.0,
                "",
                0,
                TieredCollateralBaselineStatus.REQUESTED);
    }
}
