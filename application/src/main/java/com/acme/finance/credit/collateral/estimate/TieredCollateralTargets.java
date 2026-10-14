package com.acme.finance.credit.collateral.estimate;

public final class TieredCollateralTargets {
    private TieredCollateralTargets() {}

    /** Starts a tiered collateral target in status new. */
    public static TieredCollateralTarget newTieredCollateralTarget(String code, String label) {
        return new TieredCollateralTarget(
                code,
                label,
                "",
                false,
                0.0,
                0,
                "",
                0.0,
                0.0,
                TieredCollateralTargetStatus.NEW);
    }
}
