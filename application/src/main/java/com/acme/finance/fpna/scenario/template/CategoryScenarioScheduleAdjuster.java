package com.acme.finance.fpna.scenario.template;

import java.util.Map;

public record CategoryScenarioScheduleAdjuster(Map<String, Double> factors) implements ScenarioScheduleFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ScenarioSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
