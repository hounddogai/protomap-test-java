package com.acme.finance.fpna.scenario.slot;

public record SeasonalScenarioSlotMinimumOffsetAdjuster(double weight) implements SeasonalScenarioSlotFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(SeasonalScenarioSlot item, double value) {
        return value + item.getMinimum() * weight;
    }
}
