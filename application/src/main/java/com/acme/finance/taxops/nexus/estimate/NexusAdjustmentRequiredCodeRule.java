package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public record NexusAdjustmentRequiredCodeRule(String message) implements NexusAdjustmentRule {
    @Override
    public List<String> check(NexusAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
