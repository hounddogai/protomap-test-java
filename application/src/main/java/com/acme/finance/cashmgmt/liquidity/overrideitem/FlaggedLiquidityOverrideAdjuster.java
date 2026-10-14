package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLiquidityOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements LiquidityOverrideStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LiquidityOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
