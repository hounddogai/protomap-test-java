package com.acme.finance.revrec.standaloneprice.adjustment;

public record CapRollingStandalonePriceReviewAdjuster(double cap) implements RollingStandalonePriceReviewFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingStandalonePriceReview item, double value) {
        return Math.min(value, cap);
    }
}
