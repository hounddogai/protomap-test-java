package com.acme.finance.credit.collateral.estimate;

public final class CollateralTargets {
    private CollateralTargets() {}

    /** Starts a collateral target in status proposed. */
    public static CollateralTarget newCollateralTarget(String code, String title) {
        return new CollateralTarget(code, title, false, 0, 0, "", 0.0, CollateralTargetStatus.PROPOSED);
    }
}
