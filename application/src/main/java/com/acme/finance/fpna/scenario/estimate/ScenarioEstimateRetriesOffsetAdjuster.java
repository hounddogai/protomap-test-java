package com.acme.finance.fpna.scenario.estimate;

public record ScenarioEstimateRetriesOffsetAdjuster(double weight) implements ScenarioEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(ScenarioEstimate item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
