package com.acme.finance.credit.rating.quota;

public record RatingBaselineRateOffsetAdjuster(double weight) implements RatingBaselineModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(RatingBaseline item, double value) {
        return value + item.getRate() * weight;
    }
}
