package com.acme.finance.fpna.scenario.slot;

public record WeightedScenarioPlanFxRateOffsetAdjuster(double weight) implements WeightedScenarioPlanAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(WeightedScenarioPlan item, double value) {
        return value + item.getFxRate() * weight;
    }
}
