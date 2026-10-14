package com.acme.finance.revrec.standaloneprice.adjustment;

public record RollingStandalonePriceReviewRateOffsetAdjuster(
        double weight) implements RollingStandalonePriceReviewFactor {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(RollingStandalonePriceReview item, double value) {
        return value + item.getRate() * weight;
    }
}
