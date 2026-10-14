package com.acme.finance.cashmgmt.pool.template;

import java.util.Map;

public record LabelPoolLedgerAdjuster(Map<String, Double> factors) implements PoolLedgerAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PoolLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
