package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedPoolTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedPoolTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedPoolTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
