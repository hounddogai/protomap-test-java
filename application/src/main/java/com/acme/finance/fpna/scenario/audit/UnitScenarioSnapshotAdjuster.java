package com.acme.finance.fpna.scenario.audit;

import java.util.Map;

public record UnitScenarioSnapshotAdjuster(Map<String, Double> factors) implements ScenarioSnapshotStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(ScenarioSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
