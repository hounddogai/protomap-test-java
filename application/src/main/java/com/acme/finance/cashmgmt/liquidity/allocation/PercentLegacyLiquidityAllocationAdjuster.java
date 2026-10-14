package com.acme.finance.cashmgmt.liquidity.allocation;

public record PercentLegacyLiquidityAllocationAdjuster(double percent) implements LegacyLiquidityAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyLiquidityAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
