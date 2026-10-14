package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public record ForecastEntryCapacityRangeRule(int min, int max) implements ForecastEntryRule {
    @Override
    public List<String> check(ForecastEntry item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
