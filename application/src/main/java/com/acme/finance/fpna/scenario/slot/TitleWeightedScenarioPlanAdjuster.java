package com.acme.finance.fpna.scenario.slot;

import java.util.Map;

public record TitleWeightedScenarioPlanAdjuster(Map<String, Double> factors) implements WeightedScenarioPlanAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedScenarioPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
