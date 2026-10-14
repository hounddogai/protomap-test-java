package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPoolBaselineAdjuster(Registry flags, String flag, double percent) implements PoolBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PoolBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
