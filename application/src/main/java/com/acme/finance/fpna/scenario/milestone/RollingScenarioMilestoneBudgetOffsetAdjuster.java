package com.acme.finance.fpna.scenario.milestone;

public record RollingScenarioMilestoneBudgetOffsetAdjuster(double weight) implements RollingScenarioMilestoneStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(RollingScenarioMilestone item, double value) {
        return value + item.getBudget() * weight;
    }
}
