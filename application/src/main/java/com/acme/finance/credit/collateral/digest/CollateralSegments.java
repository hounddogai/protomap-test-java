package com.acme.finance.credit.collateral.digest;

public final class CollateralSegments {
    private CollateralSegments() {}

    /** Starts a collateral segment in status created. */
    public static CollateralSegment newCollateralSegment(String code, String title) {
        return new CollateralSegment(
                code,
                title,
                false,
                "",
                0.0,
                0.0,
                0,
                0.0,
                "",
                0,
                false,
                CollateralSegmentStatus.CREATED);
    }
}
