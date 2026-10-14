package com.acme.finance.fpna.scenario.forecast;

import java.util.Map;

public record CountryAdaptiveScenarioScheduleAdjuster(
        Map<String, Double> factors) implements AdaptiveScenarioScheduleAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(AdaptiveScenarioSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
