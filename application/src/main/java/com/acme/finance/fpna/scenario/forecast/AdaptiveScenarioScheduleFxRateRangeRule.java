package com.acme.finance.fpna.scenario.forecast;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScenarioScheduleFxRateRangeRule(double min, double max) implements AdaptiveScenarioScheduleRule {
    @Override
    public List<String> check(AdaptiveScenarioSchedule item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
