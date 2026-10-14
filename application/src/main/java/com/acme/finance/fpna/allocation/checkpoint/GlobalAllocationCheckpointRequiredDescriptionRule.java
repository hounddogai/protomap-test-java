package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationCheckpointRequiredDescriptionRule(
        String message) implements GlobalAllocationCheckpointRule {
    @Override
    public List<String> check(GlobalAllocationCheckpoint item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
