package com.acme.finance.taxops.taxlot.rollup;

public final class TaxLotSegments {
    private TaxLotSegments() {}

    /** Starts a tax lot segment in status created. */
    public static TaxLotSegment newTaxLotSegment(String code, String label) {
        return new TaxLotSegment(code, label, "", 0, "", TaxLotSegmentStatus.CREATED);
    }
}
