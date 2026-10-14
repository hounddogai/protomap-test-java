package com.acme.finance.cashmgmt.liquidity.entry;

public record CapRollingLiquidityEntryAdjuster(double cap) implements RollingLiquidityEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingLiquidityEntry item, double value) {
        return Math.min(value, cap);
    }
}
