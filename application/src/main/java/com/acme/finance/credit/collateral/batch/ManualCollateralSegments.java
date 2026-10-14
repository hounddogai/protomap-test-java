package com.acme.finance.credit.collateral.batch;

public final class ManualCollateralSegments {
    private ManualCollateralSegments() {}

    /** Starts a manual collateral segment in status requested. */
    public static ManualCollateralSegment newManualCollateralSegment(String code, String title) {
        return new ManualCollateralSegment(code, title, 0, 0, "", 0, "", ManualCollateralSegmentStatus.REQUESTED);
    }
}
