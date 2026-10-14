package com.acme.finance.credit.collateral.recorditem;

public final class LenientCollateralTargets {
    private LenientCollateralTargets() {}

    /** Starts a lenient collateral target in status new. */
    public static LenientCollateralTarget newLenientCollateralTarget(String code, String name) {
        return new LenientCollateralTarget(
                code,
                name,
                0.0,
                0,
                0,
                0.0,
                "",
                0,
                0.0,
                "",
                0.0,
                LenientCollateralTargetStatus.NEW);
    }
}
