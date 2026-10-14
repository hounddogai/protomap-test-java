package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public record CappedForecastBatchFxRateRangeRule(double min, double max) implements CappedForecastBatchRule {
    @Override
    public List<String> check(CappedForecastBatch item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
