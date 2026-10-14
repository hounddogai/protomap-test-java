package com.acme.finance.cashmgmt.pool.metric;

import java.util.ArrayList;
import java.util.List;

public record PoolMetricRequiredCountryRule(String message) implements PoolMetricRule {
    @Override
    public List<String> check(PoolMetric item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
