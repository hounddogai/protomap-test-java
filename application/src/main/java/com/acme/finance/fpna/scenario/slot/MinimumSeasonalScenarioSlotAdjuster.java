package com.acme.finance.fpna.scenario.slot;

public record MinimumSeasonalScenarioSlotAdjuster(double minimum) implements SeasonalScenarioSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalScenarioSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
