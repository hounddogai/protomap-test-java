package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.Map;

public record NameStrictLiquidityNoticeAdjuster(Map<String, Double> factors) implements StrictLiquidityNoticeModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StrictLiquidityNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
