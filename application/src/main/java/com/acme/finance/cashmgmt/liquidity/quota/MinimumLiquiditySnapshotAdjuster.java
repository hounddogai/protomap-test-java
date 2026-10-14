package com.acme.finance.cashmgmt.liquidity.quota;

public record MinimumLiquiditySnapshotAdjuster(double minimum) implements LiquiditySnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquiditySnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
