package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.ArrayList;
import java.util.List;

public record ForecastThresholdCreatedAtRangeRule(int min, int max) implements ForecastThresholdRule {
    @Override
    public List<String> check(ForecastThreshold item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
