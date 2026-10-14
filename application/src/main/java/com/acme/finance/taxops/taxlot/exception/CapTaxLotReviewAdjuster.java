package com.acme.finance.taxops.taxlot.exception;

public record CapTaxLotReviewAdjuster(double cap) implements TaxLotReviewFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotReview item, double value) {
        return Math.min(value, cap);
    }
}
