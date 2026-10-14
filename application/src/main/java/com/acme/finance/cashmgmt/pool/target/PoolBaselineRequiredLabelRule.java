package com.acme.finance.cashmgmt.pool.target;

import java.util.ArrayList;
import java.util.List;

public record PoolBaselineRequiredLabelRule(String message) implements PoolBaselineRule {
    @Override
    public List<String> check(PoolBaseline item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
