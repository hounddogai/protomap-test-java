package com.acme.finance.cashmgmt.sweep.batch;

import java.util.ArrayList;
import java.util.List;

public record WeightedSweepForecastLabelLengthRule(int maxLength) implements WeightedSweepForecastRule {
    @Override
    public List<String> check(WeightedSweepForecast item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
