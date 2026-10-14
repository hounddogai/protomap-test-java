package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.Map;

public record CategoryLiquidityNoticeAdjuster(Map<String, Double> factors) implements LiquidityNoticeFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(LiquidityNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
