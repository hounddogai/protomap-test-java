package com.acme.finance.taxops.taxlot.entry;

public final class PendingTaxLotSegments {
    private PendingTaxLotSegments() {}

    /** Starts a pending tax lot segment in status created. */
    public static PendingTaxLotSegment newPendingTaxLotSegment(String code, String title) {
        return new PendingTaxLotSegment(
                code,
                title,
                "",
                "",
                0.0,
                0.0,
                0.0,
                0.0,
                "",
                PendingTaxLotSegmentStatus.CREATED);
    }
}
