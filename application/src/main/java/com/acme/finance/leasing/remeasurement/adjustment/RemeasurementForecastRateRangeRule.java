package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementForecastRateRangeRule(double min, double max) implements RemeasurementForecastRule {
    @Override
    public List<String> check(RemeasurementForecast item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
