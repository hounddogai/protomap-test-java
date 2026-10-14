package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public record ForecastVarianceTitleLengthRule(int maxLength) implements ForecastVarianceRule {
    @Override
    public List<String> check(ForecastVariance item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
