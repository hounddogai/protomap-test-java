package com.acme.finance.fpna.scenario.claim;

import java.util.Map;

public record UnitLegacyScenarioRequestAdjuster(Map<String, Double> factors) implements LegacyScenarioRequestAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(LegacyScenarioRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
