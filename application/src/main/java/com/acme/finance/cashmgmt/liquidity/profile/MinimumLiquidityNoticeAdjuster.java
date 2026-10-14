package com.acme.finance.cashmgmt.liquidity.profile;

public record MinimumLiquidityNoticeAdjuster(double minimum) implements LiquidityNoticeFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquidityNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
