package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public record RollingForecastCycleRequiredCodeRule(String message) implements RollingForecastCycleRule {
    @Override
    public List<String> check(RollingForecastCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
