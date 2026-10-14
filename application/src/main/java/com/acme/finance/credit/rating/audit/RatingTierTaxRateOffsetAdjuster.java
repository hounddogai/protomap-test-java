package com.acme.finance.credit.rating.audit;

public record RatingTierTaxRateOffsetAdjuster(double weight) implements RatingTierFactor {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(RatingTier item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
