package com.acme.finance.credit.collateral.target;

public final class PrimaryCollateralTargets {
    private PrimaryCollateralTargets() {}

    /** Starts a primary collateral target in status requested. */
    public static PrimaryCollateralTarget newPrimaryCollateralTarget(String code, String title) {
        return new PrimaryCollateralTarget(code, title, 0.0, 0.0, 0.0, 0, PrimaryCollateralTargetStatus.REQUESTED);
    }
}
