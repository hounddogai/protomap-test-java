package com.acme.finance.cashmgmt.forecast.forecastreservation;

import java.util.ArrayList;
import java.util.List;

public record RollingForecastRecordRequiredCodeRule(String message) implements RollingForecastRecordRule {
    @Override
    public List<String> check(RollingForecastRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
