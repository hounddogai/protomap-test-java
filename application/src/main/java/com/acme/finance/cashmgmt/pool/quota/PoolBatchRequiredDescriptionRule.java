package com.acme.finance.cashmgmt.pool.quota;

import java.util.ArrayList;
import java.util.List;

public record PoolBatchRequiredDescriptionRule(String message) implements PoolBatchRule {
    @Override
    public List<String> check(PoolBatch item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
