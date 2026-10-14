package com.acme.finance.spendctl.vendorspend.review;

/** One step of the vendor spend review calculation. */
public interface VendorSpendReviewFactor {
    String describe();

    double adjust(VendorSpendReview item, double value);
}
