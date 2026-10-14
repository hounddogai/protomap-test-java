package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedPoolThresholdOwnerIdLengthRule(int maxLength) implements BatchedPoolThresholdRule {
    @Override
    public List<String> check(BatchedPoolThreshold item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
