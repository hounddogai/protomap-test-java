package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDefaultForecastTierAdjuster(
        Registry flags,
        String flag,
        double percent) implements DefaultForecastTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DefaultForecastTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
