package com.acme.finance.fpna.scenario.notice;

import java.util.Map;

public record LabelScenarioTierAdjuster(Map<String, Double> factors) implements ScenarioTierAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScenarioTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
