package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityTemplateAdjuster(double step) implements LiquidityTemplateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
