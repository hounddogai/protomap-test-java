package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledLiquidityProfileAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledLiquidityProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledLiquidityProfile item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
