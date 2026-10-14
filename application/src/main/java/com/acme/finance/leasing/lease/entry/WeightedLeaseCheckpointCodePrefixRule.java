package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedLeaseCheckpointCodePrefixRule(String prefix) implements WeightedLeaseCheckpointRule {
    @Override
    public List<String> check(WeightedLeaseCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
