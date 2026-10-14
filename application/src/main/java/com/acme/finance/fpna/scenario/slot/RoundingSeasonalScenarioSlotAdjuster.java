package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalScenarioSlotAdjuster(double step) implements SeasonalScenarioSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalScenarioSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
