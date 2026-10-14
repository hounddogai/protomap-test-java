package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingSweepForecastAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingSweepForecastModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingSweepForecast item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
