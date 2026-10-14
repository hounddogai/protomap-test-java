package com.acme.finance.cashmgmt.pool.quota;

import java.util.List;

public record TieredPoolQuotaAdjuster(List<Double> bounds, List<Double> rates) implements PoolQuotaFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PoolQuota item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
