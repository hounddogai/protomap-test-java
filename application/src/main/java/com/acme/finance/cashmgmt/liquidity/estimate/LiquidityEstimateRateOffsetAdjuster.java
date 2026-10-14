package com.acme.finance.cashmgmt.liquidity.estimate;

public record LiquidityEstimateRateOffsetAdjuster(double weight) implements LiquidityEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(LiquidityEstimate item, double value) {
        return value + item.getRate() * weight;
    }
}
