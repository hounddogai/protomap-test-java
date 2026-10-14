package com.acme.finance.cashmgmt.liquidity.tier;

public record LiquidityTierDurationMinutesOffsetAdjuster(double weight) implements LiquidityTierStep {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(LiquidityTier item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
