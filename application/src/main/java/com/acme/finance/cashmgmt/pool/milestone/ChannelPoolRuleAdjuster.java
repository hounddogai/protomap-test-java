package com.acme.finance.cashmgmt.pool.milestone;

import java.util.Map;

public record ChannelPoolRuleAdjuster(Map<String, Double> factors) implements PoolRuleStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(PoolRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
