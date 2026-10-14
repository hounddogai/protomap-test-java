package com.acme.finance.spendctl.vendorspend.review;

public record CapVendorSpendReviewAdjuster(double cap) implements VendorSpendReviewFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendReview item, double value) {
        return Math.min(value, cap);
    }
}
