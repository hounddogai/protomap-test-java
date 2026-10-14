package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record PoolSnapshotQuantityRangeRule(int min, int max) implements PoolSnapshotRule {
    @Override
    public List<String> check(PoolSnapshot item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
