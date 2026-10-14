package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedLeasePolicyEndsAtRangeRule(int min, int max) implements BatchedLeasePolicyRule {
    @Override
    public List<String> check(BatchedLeasePolicy item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
