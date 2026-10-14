package com.acme.finance.taxops.taxreturn.recorditem;

public final class TaxReturnSegments {
    private TaxReturnSegments() {}

    /** Starts a tax return segment in status planned. */
    public static TaxReturnSegment newTaxReturnSegment(String code, String name) {
        return new TaxReturnSegment(code, name, "", 0.0, 0.0, "", false, TaxReturnSegmentStatus.PLANNED);
    }
}
