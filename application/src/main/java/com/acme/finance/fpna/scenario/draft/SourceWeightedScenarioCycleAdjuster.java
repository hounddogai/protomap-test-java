package com.acme.finance.fpna.scenario.draft;

import java.util.Map;

public record SourceWeightedScenarioCycleAdjuster(Map<String, Double> factors) implements WeightedScenarioCycleFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(WeightedScenarioCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
