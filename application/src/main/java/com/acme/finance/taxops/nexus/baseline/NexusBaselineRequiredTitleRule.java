package com.acme.finance.taxops.nexus.baseline;

import java.util.ArrayList;
import java.util.List;

public record NexusBaselineRequiredTitleRule(String message) implements NexusBaselineRule {
    @Override
    public List<String> check(NexusBaseline item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
