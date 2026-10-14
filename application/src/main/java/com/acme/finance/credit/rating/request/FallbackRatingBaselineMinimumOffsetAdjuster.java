package com.acme.finance.credit.rating.request;

public record FallbackRatingBaselineMinimumOffsetAdjuster(double weight) implements FallbackRatingBaselineFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(FallbackRatingBaseline item, double value) {
        return value + item.getMinimum() * weight;
    }
}
