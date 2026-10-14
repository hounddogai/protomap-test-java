package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalLiquidityMappingAdjuster(double step) implements GlobalLiquidityMappingAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalLiquidityMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
