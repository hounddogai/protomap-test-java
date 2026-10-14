package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingLiquidityEntryAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingLiquidityEntryAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingLiquidityEntry item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
