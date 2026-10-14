package com.acme.finance.fpna.scenario.allocation;

import java.util.Map;

public record SourceScenarioTargetAdjuster(Map<String, Double> factors) implements ScenarioTargetAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ScenarioTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
