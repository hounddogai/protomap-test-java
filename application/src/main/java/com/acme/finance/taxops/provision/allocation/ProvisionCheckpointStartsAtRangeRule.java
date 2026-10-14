package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionCheckpointStartsAtRangeRule(int min, int max) implements ProvisionCheckpointRule {
    @Override
    public List<String> check(ProvisionCheckpoint item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
