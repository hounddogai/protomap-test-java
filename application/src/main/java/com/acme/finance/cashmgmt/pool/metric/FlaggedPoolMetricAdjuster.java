package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPoolMetricAdjuster(Registry flags, String flag, double percent) implements PoolMetricModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PoolMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
