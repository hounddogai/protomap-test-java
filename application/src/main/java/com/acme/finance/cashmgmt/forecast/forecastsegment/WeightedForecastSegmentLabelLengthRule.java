package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastSegmentLabelLengthRule(int maxLength) implements WeightedForecastSegmentRule {
    @Override
    public List<String> check(WeightedForecastSegment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
