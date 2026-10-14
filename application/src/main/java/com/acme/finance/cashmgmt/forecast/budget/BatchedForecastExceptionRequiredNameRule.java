package com.acme.finance.cashmgmt.forecast.budget;

import java.util.ArrayList;
import java.util.List;

public record BatchedForecastExceptionRequiredNameRule(String message) implements BatchedForecastExceptionRule {
    @Override
    public List<String> check(BatchedForecastException item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
