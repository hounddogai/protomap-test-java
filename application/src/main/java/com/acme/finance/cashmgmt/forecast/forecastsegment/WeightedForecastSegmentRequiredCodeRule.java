package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastSegmentRequiredCodeRule(String message) implements WeightedForecastSegmentRule {
    @Override
    public List<String> check(WeightedForecastSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
