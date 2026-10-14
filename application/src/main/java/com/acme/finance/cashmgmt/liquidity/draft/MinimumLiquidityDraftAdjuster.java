package com.acme.finance.cashmgmt.liquidity.draft;

public record MinimumLiquidityDraftAdjuster(double minimum) implements LiquidityDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquidityDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
