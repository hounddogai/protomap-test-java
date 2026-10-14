package com.acme.finance.fpna.scenario.notice;

public record ScenarioTierCostOffsetAdjuster(double weight) implements ScenarioTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(ScenarioTier item, double value) {
        return value + item.getCost() * weight;
    }
}
