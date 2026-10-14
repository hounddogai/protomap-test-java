package com.acme.finance.spendctl.vendorspend.variance;

public final class VendorSpendSegments {
    private VendorSpendSegments() {}

    /** Starts a vendor spend segment in status proposed. */
    public static VendorSpendSegment newVendorSpendSegment(String code, String label) {
        return new VendorSpendSegment(code, label, 0.0, 0, "", "", 0, VendorSpendSegmentStatus.PROPOSED);
    }
}
