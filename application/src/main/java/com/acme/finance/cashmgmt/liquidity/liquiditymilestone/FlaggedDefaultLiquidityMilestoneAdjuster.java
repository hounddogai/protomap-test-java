package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDefaultLiquidityMilestoneAdjuster(
        Registry flags,
        String flag,
        double percent) implements DefaultLiquidityMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DefaultLiquidityMilestone item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
