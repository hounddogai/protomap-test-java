package com.acme.finance.spendctl.vendorspend.review;

public record MinimumVendorSpendReviewAdjuster(double minimum) implements VendorSpendReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VendorSpendReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
