package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.Map;

public record ChannelBatchedLiquidityNoticeAdjuster(
        Map<String, Double> factors) implements BatchedLiquidityNoticeAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(BatchedLiquidityNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
