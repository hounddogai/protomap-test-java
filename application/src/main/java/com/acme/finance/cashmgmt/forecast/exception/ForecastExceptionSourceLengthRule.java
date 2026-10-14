package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public record ForecastExceptionSourceLengthRule(int maxLength) implements ForecastExceptionRule {
    @Override
    public List<String> check(ForecastException item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
