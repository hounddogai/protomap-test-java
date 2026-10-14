package com.acme.finance.cashmgmt.liquidity.variance;

public record PercentStrictLiquidityNoticeAdjuster(double percent) implements StrictLiquidityNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictLiquidityNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
