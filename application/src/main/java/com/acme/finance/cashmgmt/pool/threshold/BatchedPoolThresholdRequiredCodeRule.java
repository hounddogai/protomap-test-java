package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedPoolThresholdRequiredCodeRule(String message) implements BatchedPoolThresholdRule {
    @Override
    public List<String> check(BatchedPoolThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
