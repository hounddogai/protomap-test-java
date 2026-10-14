package com.acme.finance.cashmgmt.pool.metric;

import java.util.ArrayList;
import java.util.List;

public record PoolMetricRequiredCodeRule(String message) implements PoolMetricRule {
    @Override
    public List<String> check(PoolMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
