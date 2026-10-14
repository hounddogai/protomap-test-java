package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public record MinimumBatchedLiquidityNoticeAdjuster(double minimum) implements BatchedLiquidityNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedLiquidityNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
