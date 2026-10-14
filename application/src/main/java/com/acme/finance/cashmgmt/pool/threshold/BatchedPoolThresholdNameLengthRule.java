package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedPoolThresholdNameLengthRule(int maxLength) implements BatchedPoolThresholdRule {
    @Override
    public List<String> check(BatchedPoolThreshold item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
