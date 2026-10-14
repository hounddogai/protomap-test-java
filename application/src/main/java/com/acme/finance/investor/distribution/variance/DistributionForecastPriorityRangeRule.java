package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public record DistributionForecastPriorityRangeRule(int min, int max) implements DistributionForecastRule {
    @Override
    public List<String> check(DistributionForecast item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
