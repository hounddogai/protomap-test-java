package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record NexusVarianceRequiredNameRule(String message) implements NexusVarianceRule {
    @Override
    public List<String> check(NexusVariance item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
