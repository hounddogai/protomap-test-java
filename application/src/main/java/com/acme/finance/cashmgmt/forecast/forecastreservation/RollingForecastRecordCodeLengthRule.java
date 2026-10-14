package com.acme.finance.cashmgmt.forecast.forecastreservation;

import java.util.ArrayList;
import java.util.List;

public record RollingForecastRecordCodeLengthRule(int maxLength) implements RollingForecastRecordRule {
    @Override
    public List<String> check(RollingForecastRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
