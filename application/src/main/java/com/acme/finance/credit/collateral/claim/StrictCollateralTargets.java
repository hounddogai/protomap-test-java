package com.acme.finance.credit.collateral.claim;

public final class StrictCollateralTargets {
    private StrictCollateralTargets() {}

    /** Starts a strict collateral target in status requested. */
    public static StrictCollateralTarget newStrictCollateralTarget(String code, String name) {
        return new StrictCollateralTarget(code, name, 0, "", "", false, "", StrictCollateralTargetStatus.REQUESTED);
    }
}
