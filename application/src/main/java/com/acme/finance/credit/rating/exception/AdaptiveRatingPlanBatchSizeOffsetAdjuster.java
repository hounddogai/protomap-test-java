package com.acme.finance.credit.rating.exception;

public record AdaptiveRatingPlanBatchSizeOffsetAdjuster(double weight) implements AdaptiveRatingPlanModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(AdaptiveRatingPlan item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
