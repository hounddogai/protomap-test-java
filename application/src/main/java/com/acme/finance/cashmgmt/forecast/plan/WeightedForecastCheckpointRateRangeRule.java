package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastCheckpointRateRangeRule(
        double min,
        double max) implements WeightedForecastCheckpointRule {
    @Override
    public List<String> check(WeightedForecastCheckpoint item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
