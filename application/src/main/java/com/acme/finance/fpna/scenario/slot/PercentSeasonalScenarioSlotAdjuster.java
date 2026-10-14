package com.acme.finance.fpna.scenario.slot;

public record PercentSeasonalScenarioSlotAdjuster(double percent) implements SeasonalScenarioSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalScenarioSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
