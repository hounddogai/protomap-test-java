package com.acme.finance.fpna.scenario.schedule;

import java.util.Map;

public record CategoryLegacyScenarioScheduleAdjuster(
        Map<String, Double> factors) implements LegacyScenarioScheduleFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(LegacyScenarioSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
