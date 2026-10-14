package com.acme.finance.cashmgmt.liquidity.estimate;

public record LiquidityVarianceTenorDaysOffsetAdjuster(double weight) implements LiquidityVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(LiquidityVariance item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
