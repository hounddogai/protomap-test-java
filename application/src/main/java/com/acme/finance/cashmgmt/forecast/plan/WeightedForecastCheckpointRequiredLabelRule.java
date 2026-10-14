package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastCheckpointRequiredLabelRule(String message) implements WeightedForecastCheckpointRule {
    @Override
    public List<String> check(WeightedForecastCheckpoint item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
