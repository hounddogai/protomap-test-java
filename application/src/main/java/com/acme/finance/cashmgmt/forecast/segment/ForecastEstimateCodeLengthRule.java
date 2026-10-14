package com.acme.finance.cashmgmt.forecast.segment;

import java.util.ArrayList;
import java.util.List;

public record ForecastEstimateCodeLengthRule(int maxLength) implements ForecastEstimateRule {
    @Override
    public List<String> check(ForecastEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
