package com.acme.finance.cashmgmt.pool.mapping;

import java.util.ArrayList;
import java.util.List;

public record PoolMappingRequiredLabelRule(String message) implements PoolMappingRule {
    @Override
    public List<String> check(PoolMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
