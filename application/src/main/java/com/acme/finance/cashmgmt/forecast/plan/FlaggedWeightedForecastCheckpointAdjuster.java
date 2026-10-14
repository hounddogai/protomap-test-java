package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedForecastCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedForecastCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedForecastCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
