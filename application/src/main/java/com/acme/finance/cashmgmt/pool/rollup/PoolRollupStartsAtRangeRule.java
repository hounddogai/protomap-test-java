package com.acme.finance.cashmgmt.pool.rollup;

import java.util.ArrayList;
import java.util.List;

public record PoolRollupStartsAtRangeRule(int min, int max) implements PoolRollupRule {
    @Override
    public List<String> check(PoolRollup item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
