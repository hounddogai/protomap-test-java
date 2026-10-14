package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendReviewAdjuster(double step) implements VendorSpendReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
