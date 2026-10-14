package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredForecastMetricAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredForecastMetricModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredForecastMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
