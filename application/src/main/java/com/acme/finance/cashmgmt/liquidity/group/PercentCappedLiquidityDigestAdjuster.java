package com.acme.finance.cashmgmt.liquidity.group;

public record PercentCappedLiquidityDigestAdjuster(double percent) implements CappedLiquidityDigestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedLiquidityDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
