package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPoolMetricMarginRangeRule(double min, double max) implements SeasonalPoolMetricRule {
    @Override
    public List<String> check(SeasonalPoolMetric item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
