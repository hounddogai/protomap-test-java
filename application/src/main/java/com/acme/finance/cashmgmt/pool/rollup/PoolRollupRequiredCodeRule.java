package com.acme.finance.cashmgmt.pool.rollup;

import java.util.ArrayList;
import java.util.List;

public record PoolRollupRequiredCodeRule(String message) implements PoolRollupRule {
    @Override
    public List<String> check(PoolRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
