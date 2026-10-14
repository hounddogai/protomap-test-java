package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedPoolThresholdRequiredNameRule(String message) implements BatchedPoolThresholdRule {
    @Override
    public List<String> check(BatchedPoolThreshold item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
