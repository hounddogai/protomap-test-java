package com.acme.finance.fpna.scenario.audit;

public record GlobalScenarioRollupSequenceOffsetAdjuster(double weight) implements GlobalScenarioRollupStep {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(GlobalScenarioRollup item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
