package com.acme.finance.cashmgmt.liquidity.draft;

import java.util.Map;

public record CategoryLiquidityDraftAdjuster(Map<String, Double> factors) implements LiquidityDraftFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(LiquidityDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
