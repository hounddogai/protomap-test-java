package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityMappingAdjuster(double step) implements LiquidityMappingAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
