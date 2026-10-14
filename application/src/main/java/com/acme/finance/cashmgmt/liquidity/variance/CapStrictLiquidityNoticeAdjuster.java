package com.acme.finance.cashmgmt.liquidity.variance;

public record CapStrictLiquidityNoticeAdjuster(double cap) implements StrictLiquidityNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictLiquidityNotice item, double value) {
        return Math.min(value, cap);
    }
}
