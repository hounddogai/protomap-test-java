package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.List;

public record PoolEstimateRequiredCodeRule(String message) implements PoolEstimateRule {
    @Override
    public List<String> check(PoolEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
