package com.acme.finance.cashmgmt.liquidity.draft;

public record PercentLiquidityDraftAdjuster(double percent) implements LiquidityDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
