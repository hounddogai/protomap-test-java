package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedLiquidityVarianceAdjuster(double step) implements CappedLiquidityVarianceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedLiquidityVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
