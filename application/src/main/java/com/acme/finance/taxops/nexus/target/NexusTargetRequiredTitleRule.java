package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public record NexusTargetRequiredTitleRule(String message) implements NexusTargetRule {
    @Override
    public List<String> check(NexusTarget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
