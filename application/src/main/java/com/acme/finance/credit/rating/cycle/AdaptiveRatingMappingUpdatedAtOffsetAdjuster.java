package com.acme.finance.credit.rating.cycle;

public record AdaptiveRatingMappingUpdatedAtOffsetAdjuster(double weight) implements AdaptiveRatingMappingStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(AdaptiveRatingMapping item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
