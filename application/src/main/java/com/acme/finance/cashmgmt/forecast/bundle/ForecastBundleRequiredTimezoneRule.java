package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public record ForecastBundleRequiredTimezoneRule(String message) implements ForecastBundleRule {
    @Override
    public List<String> check(ForecastBundle item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
