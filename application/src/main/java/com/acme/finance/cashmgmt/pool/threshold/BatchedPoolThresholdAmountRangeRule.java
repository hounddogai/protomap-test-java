package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedPoolThresholdAmountRangeRule(double min, double max) implements BatchedPoolThresholdRule {
    @Override
    public List<String> check(BatchedPoolThreshold item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
