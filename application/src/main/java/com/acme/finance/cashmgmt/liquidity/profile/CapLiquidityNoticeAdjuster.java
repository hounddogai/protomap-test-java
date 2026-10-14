package com.acme.finance.cashmgmt.liquidity.profile;

public record CapLiquidityNoticeAdjuster(double cap) implements LiquidityNoticeFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityNotice item, double value) {
        return Math.min(value, cap);
    }
}
