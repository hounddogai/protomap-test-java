package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementForecastRequiredTimezoneRule(
        String message) implements LenientRemeasurementForecastRule {
    @Override
    public List<String> check(LenientRemeasurementForecast item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
