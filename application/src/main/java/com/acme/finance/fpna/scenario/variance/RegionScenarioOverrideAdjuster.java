package com.acme.finance.fpna.scenario.variance;

import java.util.Map;

public record RegionScenarioOverrideAdjuster(Map<String, Double> factors) implements ScenarioOverrideAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ScenarioOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
