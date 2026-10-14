package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public record ForecastExceptionRequiredCodeRule(String message) implements ForecastExceptionRule {
    @Override
    public List<String> check(ForecastException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
