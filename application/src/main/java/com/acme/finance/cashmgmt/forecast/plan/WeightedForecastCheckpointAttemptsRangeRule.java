package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastCheckpointAttemptsRangeRule(int min, int max) implements WeightedForecastCheckpointRule {
    @Override
    public List<String> check(WeightedForecastCheckpoint item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
