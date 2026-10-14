package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public record WeightedLeaseCheckpointRequiredNameRule(String message) implements WeightedLeaseCheckpointRule {
    @Override
    public List<String> check(WeightedLeaseCheckpoint item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
