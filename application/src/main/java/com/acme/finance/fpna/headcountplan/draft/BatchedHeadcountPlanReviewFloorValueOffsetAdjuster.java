package com.acme.finance.fpna.headcountplan.draft;

public record BatchedHeadcountPlanReviewFloorValueOffsetAdjuster(
        double weight) implements BatchedHeadcountPlanReviewStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(BatchedHeadcountPlanReview item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
