package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.ArrayList;
import java.util.List;

public record ForecastThresholdCodeLengthRule(int maxLength) implements ForecastThresholdRule {
    @Override
    public List<String> check(ForecastThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
