package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastVarianceLabelLengthRule(int maxLength) implements WeightedForecastVarianceRule {
    @Override
    public List<String> check(WeightedForecastVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
