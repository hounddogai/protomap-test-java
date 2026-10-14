package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record NexusThresholdRequiredCodeRule(String message) implements NexusThresholdRule {
    @Override
    public List<String> check(NexusThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
