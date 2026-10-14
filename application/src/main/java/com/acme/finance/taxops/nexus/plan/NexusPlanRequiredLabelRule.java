package com.acme.finance.taxops.nexus.plan;

import java.util.ArrayList;
import java.util.List;

public record NexusPlanRequiredLabelRule(String message) implements NexusPlanRule {
    @Override
    public List<String> check(NexusPlan item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
