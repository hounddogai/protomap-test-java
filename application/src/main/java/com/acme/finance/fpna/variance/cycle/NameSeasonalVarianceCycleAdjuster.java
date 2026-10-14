package com.acme.finance.fpna.variance.cycle;

import java.util.Map;

public record NameSeasonalVarianceCycleAdjuster(Map<String, Double> factors) implements SeasonalVarianceCycleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(SeasonalVarianceCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
