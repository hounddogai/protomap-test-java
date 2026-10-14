package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementForecastCodePrefixRule(String prefix) implements RemeasurementForecastRule {
    @Override
    public List<String> check(RemeasurementForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
