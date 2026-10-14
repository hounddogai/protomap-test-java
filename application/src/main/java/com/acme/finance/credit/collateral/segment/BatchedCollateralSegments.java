package com.acme.finance.credit.collateral.segment;

public final class BatchedCollateralSegments {
    private BatchedCollateralSegments() {}

    /** Starts a batched collateral segment in status draft. */
    public static BatchedCollateralSegment newBatchedCollateralSegment(String code, String name) {
        return new BatchedCollateralSegment(
                code,
                name,
                0,
                0,
                0,
                0,
                0.0,
                0.0,
                0,
                "",
                BatchedCollateralSegmentStatus.DRAFT);
    }
}
