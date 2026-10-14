package com.acme.finance.credit.rating.budget;

public record RatingCycleTaxRateOffsetAdjuster(double weight) implements RatingCycleFactor {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(RatingCycle item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
