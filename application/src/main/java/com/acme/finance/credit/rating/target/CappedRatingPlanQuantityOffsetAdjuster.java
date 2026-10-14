package com.acme.finance.credit.rating.target;

public record CappedRatingPlanQuantityOffsetAdjuster(double weight) implements CappedRatingPlanStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(CappedRatingPlan item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
