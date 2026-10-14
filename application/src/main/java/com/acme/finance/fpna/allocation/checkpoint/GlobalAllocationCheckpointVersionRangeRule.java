package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationCheckpointVersionRangeRule(int min, int max) implements GlobalAllocationCheckpointRule {
    @Override
    public List<String> check(GlobalAllocationCheckpoint item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
