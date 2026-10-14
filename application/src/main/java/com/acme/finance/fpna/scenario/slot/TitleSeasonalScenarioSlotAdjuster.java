package com.acme.finance.fpna.scenario.slot;

import java.util.Map;

public record TitleSeasonalScenarioSlotAdjuster(Map<String, Double> factors) implements SeasonalScenarioSlotFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalScenarioSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
