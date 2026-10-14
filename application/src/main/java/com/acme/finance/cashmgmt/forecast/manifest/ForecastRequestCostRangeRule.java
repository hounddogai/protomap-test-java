package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public record ForecastRequestCostRangeRule(double min, double max) implements ForecastRequestRule {
    @Override
    public List<String> check(ForecastRequest item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
