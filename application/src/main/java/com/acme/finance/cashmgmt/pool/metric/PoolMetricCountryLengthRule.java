package com.acme.finance.cashmgmt.pool.metric;

import java.util.ArrayList;
import java.util.List;

public record PoolMetricCountryLengthRule(int maxLength) implements PoolMetricRule {
    @Override
    public List<String> check(PoolMetric item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
