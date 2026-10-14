package com.acme.finance.taxops.taxreturn.assignment;

public record MinimumLegacyTaxReturnReviewAdjuster(double minimum) implements LegacyTaxReturnReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyTaxReturnReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
