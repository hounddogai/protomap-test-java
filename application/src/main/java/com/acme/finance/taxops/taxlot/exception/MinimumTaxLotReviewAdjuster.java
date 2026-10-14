package com.acme.finance.taxops.taxlot.exception;

public record MinimumTaxLotReviewAdjuster(double minimum) implements TaxLotReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
