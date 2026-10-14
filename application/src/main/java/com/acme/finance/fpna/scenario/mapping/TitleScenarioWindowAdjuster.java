package com.acme.finance.fpna.scenario.mapping;

import java.util.Map;

public record TitleScenarioWindowAdjuster(Map<String, Double> factors) implements ScenarioWindowModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScenarioWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
