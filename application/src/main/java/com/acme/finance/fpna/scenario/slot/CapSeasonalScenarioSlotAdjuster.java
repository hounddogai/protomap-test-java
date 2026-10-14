package com.acme.finance.fpna.scenario.slot;

public record CapSeasonalScenarioSlotAdjuster(double cap) implements SeasonalScenarioSlotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalScenarioSlot item, double value) {
        return Math.min(value, cap);
    }
}
