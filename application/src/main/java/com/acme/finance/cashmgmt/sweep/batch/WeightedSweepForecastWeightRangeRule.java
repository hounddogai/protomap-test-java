package com.acme.finance.cashmgmt.sweep.batch;

import java.util.ArrayList;
import java.util.List;

public record WeightedSweepForecastWeightRangeRule(double min, double max) implements WeightedSweepForecastRule {
    @Override
    public List<String> check(WeightedSweepForecast item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
