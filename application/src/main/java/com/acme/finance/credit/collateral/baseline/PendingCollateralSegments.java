package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;

public final class PendingCollateralSegments {
    private PendingCollateralSegments() {}

    /** Starts a pending collateral segment in status requested. */
    public static PendingCollateralSegment newPendingCollateralSegment(String code, String name) {
        return new PendingCollateralSegment(
                code,
                name,
                "",
                "",
                0.0,
                "",
                "",
                new ArrayList<>(),
                0,
                0,
                PendingCollateralSegmentStatus.REQUESTED);
    }
}
