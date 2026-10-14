package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public record CapBatchedLiquidityNoticeAdjuster(double cap) implements BatchedLiquidityNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedLiquidityNotice item, double value) {
        return Math.min(value, cap);
    }
}
