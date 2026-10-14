package com.acme.finance.leasing.lease.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingLeasePolicyBatchSizeRangeRule(int min, int max) implements PendingLeasePolicyRule {
    @Override
    public List<String> check(PendingLeasePolicy item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
