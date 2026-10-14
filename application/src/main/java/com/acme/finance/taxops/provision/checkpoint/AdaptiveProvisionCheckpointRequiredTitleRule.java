package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveProvisionCheckpointRequiredTitleRule(String message) implements AdaptiveProvisionCheckpointRule {
    @Override
    public List<String> check(AdaptiveProvisionCheckpoint item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
