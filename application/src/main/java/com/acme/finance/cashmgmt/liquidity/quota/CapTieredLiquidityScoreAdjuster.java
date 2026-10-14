package com.acme.finance.cashmgmt.liquidity.quota;

public record CapTieredLiquidityScoreAdjuster(double cap) implements TieredLiquidityScoreStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredLiquidityScore item, double value) {
        return Math.min(value, cap);
    }
}
