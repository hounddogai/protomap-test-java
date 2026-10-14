package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public record ForecastVarianceRequiredUnitRule(String message) implements ForecastVarianceRule {
    @Override
    public List<String> check(ForecastVariance item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
