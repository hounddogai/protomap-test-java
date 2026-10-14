package com.acme.finance.cashmgmt.forecast.segment;

import java.util.ArrayList;
import java.util.List;

public record ForecastEstimateRequiredTimezoneRule(String message) implements ForecastEstimateRule {
    @Override
    public List<String> check(ForecastEstimate item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
