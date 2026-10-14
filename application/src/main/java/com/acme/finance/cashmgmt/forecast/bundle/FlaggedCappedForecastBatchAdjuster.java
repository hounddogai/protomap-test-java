package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedForecastBatchAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedForecastBatchFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedForecastBatch item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
