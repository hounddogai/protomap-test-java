package com.acme.finance.cashmgmt.sweep.batch;

import java.util.ArrayList;
import java.util.List;

public record WeightedSweepForecastRequiredCodeRule(String message) implements WeightedSweepForecastRule {
    @Override
    public List<String> check(WeightedSweepForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
