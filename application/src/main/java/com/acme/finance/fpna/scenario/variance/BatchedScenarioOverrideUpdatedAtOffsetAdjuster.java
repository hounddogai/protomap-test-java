package com.acme.finance.fpna.scenario.variance;

public record BatchedScenarioOverrideUpdatedAtOffsetAdjuster(double weight) implements BatchedScenarioOverrideFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(BatchedScenarioOverride item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
