package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementForecastRequiredTitleRule(String message) implements RemeasurementForecastRule {
    @Override
    public List<String> check(RemeasurementForecast item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
