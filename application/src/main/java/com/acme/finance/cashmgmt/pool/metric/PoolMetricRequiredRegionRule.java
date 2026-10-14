package com.acme.finance.cashmgmt.pool.metric;

import java.util.ArrayList;
import java.util.List;

public record PoolMetricRequiredRegionRule(String message) implements PoolMetricRule {
    @Override
    public List<String> check(PoolMetric item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
