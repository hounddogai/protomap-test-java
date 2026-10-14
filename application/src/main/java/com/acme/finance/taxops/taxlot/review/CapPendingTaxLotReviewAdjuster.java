package com.acme.finance.taxops.taxlot.review;

public record CapPendingTaxLotReviewAdjuster(double cap) implements PendingTaxLotReviewFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingTaxLotReview item, double value) {
        return Math.min(value, cap);
    }
}
