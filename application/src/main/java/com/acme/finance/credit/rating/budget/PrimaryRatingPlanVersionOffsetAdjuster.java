package com.acme.finance.credit.rating.budget;

public record PrimaryRatingPlanVersionOffsetAdjuster(double weight) implements PrimaryRatingPlanAdjuster {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(PrimaryRatingPlan item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
