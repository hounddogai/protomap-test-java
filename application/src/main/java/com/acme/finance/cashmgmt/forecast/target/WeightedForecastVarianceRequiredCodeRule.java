package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastVarianceRequiredCodeRule(String message) implements WeightedForecastVarianceRule {
    @Override
    public List<String> check(WeightedForecastVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
