package com.acme.finance.fpna.scenario.rollup;

import java.util.Map;

public record TitleScenarioExceptionAdjuster(Map<String, Double> factors) implements ScenarioExceptionStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScenarioException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
