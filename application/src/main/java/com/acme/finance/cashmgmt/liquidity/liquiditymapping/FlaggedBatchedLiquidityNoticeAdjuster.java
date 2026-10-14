package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedLiquidityNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedLiquidityNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedLiquidityNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
