package com.acme.finance.taxops.taxreturn.assignment;

public record CapLegacyTaxReturnReviewAdjuster(double cap) implements LegacyTaxReturnReviewFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyTaxReturnReview item, double value) {
        return Math.min(value, cap);
    }
}
