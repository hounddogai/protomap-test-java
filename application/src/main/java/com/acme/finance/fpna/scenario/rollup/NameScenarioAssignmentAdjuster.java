package com.acme.finance.fpna.scenario.rollup;

import java.util.Map;

public record NameScenarioAssignmentAdjuster(Map<String, Double> factors) implements ScenarioAssignmentFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ScenarioAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
