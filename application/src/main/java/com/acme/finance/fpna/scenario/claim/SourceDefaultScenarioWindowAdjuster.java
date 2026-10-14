package com.acme.finance.fpna.scenario.claim;

import java.util.Map;

public record SourceDefaultScenarioWindowAdjuster(
        Map<String, Double> factors) implements DefaultScenarioWindowAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(DefaultScenarioWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
