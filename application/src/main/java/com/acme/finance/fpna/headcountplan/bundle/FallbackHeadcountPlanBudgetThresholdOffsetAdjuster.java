package com.acme.finance.fpna.headcountplan.bundle;

public record FallbackHeadcountPlanBudgetThresholdOffsetAdjuster(
        double weight) implements FallbackHeadcountPlanBudgetStep {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(FallbackHeadcountPlanBudget item, double value) {
        return value + item.getThreshold() * weight;
    }
}
