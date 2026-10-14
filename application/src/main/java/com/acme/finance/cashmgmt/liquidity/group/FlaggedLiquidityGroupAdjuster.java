package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLiquidityGroupAdjuster(
        Registry flags,
        String flag,
        double percent) implements LiquidityGroupModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LiquidityGroup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
