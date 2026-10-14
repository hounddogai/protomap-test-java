package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.flags.Registry;

public record FlaggedForecastOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements ForecastOverrideStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ForecastOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
