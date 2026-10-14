package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveForecastAdjustmentUpdatedAtRangeRule(int min, int max) implements AdaptiveForecastAdjustmentRule {
    @Override
    public List<String> check(AdaptiveForecastAdjustment item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
