package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.flags.Registry;

public record FlaggedForecastVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements ForecastVarianceStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ForecastVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
