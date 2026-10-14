package com.acme.finance.cashmgmt.liquidity.quota;

public record CapLiquiditySnapshotAdjuster(double cap) implements LiquiditySnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquiditySnapshot item, double value) {
        return Math.min(value, cap);
    }
}
