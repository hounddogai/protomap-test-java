package com.acme.finance.spendctl.vendorspend.review;

public final class VendorSpendReviews {
    private VendorSpendReviews() {}

    /** Starts a vendor spend review in status open. */
    public static VendorSpendReview newVendorSpendReview(String code, String label) {
        return new VendorSpendReview(code, label, 0.0, "", 0, 0.0, 0.0, VendorSpendReviewStatus.OPEN);
    }
}
