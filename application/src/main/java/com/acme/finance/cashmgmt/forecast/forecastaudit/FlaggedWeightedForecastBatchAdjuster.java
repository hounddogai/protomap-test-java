package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedForecastBatchAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedForecastBatchFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedForecastBatch item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
