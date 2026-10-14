package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public record WeightedLeaseCheckpointTitleLengthRule(int maxLength) implements WeightedLeaseCheckpointRule {
    @Override
    public List<String> check(WeightedLeaseCheckpoint item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
