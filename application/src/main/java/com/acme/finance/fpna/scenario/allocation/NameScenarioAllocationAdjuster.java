package com.acme.finance.fpna.scenario.allocation;

import java.util.Map;

public record NameScenarioAllocationAdjuster(Map<String, Double> factors) implements ScenarioAllocationModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ScenarioAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
