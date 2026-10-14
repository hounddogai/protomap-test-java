package com.acme.finance.leasing.lease.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record LeaseCheckpointRequiredCodeRule(String message) implements LeaseCheckpointRule {
    @Override
    public List<String> check(LeaseCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
