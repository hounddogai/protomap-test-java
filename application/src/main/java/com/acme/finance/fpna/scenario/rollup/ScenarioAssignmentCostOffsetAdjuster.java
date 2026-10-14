package com.acme.finance.fpna.scenario.rollup;

public record ScenarioAssignmentCostOffsetAdjuster(double weight) implements ScenarioAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(ScenarioAssignment item, double value) {
        return value + item.getCost() * weight;
    }
}
