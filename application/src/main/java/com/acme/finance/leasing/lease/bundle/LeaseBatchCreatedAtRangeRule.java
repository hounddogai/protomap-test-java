package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public record LeaseBatchCreatedAtRangeRule(int min, int max) implements LeaseBatchRule {
    @Override
    public List<String> check(LeaseBatch item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
