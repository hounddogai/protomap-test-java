package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationCheckpointRequiredCategoryRule(String message) implements GlobalAllocationCheckpointRule {
    @Override
    public List<String> check(GlobalAllocationCheckpoint item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
