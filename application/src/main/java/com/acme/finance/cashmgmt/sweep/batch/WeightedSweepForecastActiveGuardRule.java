package com.acme.finance.cashmgmt.sweep.batch;

import java.util.ArrayList;
import java.util.List;

public record WeightedSweepForecastActiveGuardRule(int limit) implements WeightedSweepForecastRule {
    @Override
    public List<String> check(WeightedSweepForecast item) {
        if (item.isActive() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while active", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
