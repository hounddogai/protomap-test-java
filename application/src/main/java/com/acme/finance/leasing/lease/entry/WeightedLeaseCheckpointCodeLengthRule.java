package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public record WeightedLeaseCheckpointCodeLengthRule(int maxLength) implements WeightedLeaseCheckpointRule {
    @Override
    public List<String> check(WeightedLeaseCheckpoint item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
