package com.acme.finance.spendctl.vendorspend.spendvariance;

public final class FallbackVendorSpendSegments {
    private FallbackVendorSpendSegments() {}

    /** Starts a fallback vendor spend segment in status idle. */
    public static FallbackVendorSpendSegment newFallbackVendorSpendSegment(String code, String label) {
        return new FallbackVendorSpendSegment(code, label, "", 0.0, "", 0.0, FallbackVendorSpendSegmentStatus.IDLE);
    }
}
