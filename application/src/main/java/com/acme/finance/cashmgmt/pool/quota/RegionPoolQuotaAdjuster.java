package com.acme.finance.cashmgmt.pool.quota;

import java.util.Map;

public record RegionPoolQuotaAdjuster(Map<String, Double> factors) implements PoolQuotaFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PoolQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
