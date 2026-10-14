package com.acme.finance.fpna.scenario.forecast;

import java.util.List;

public record TieredAdaptiveScenarioScheduleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveScenarioScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveScenarioSchedule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
