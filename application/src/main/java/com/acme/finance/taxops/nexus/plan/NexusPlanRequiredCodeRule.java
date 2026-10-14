package com.acme.finance.taxops.nexus.plan;

import java.util.ArrayList;
import java.util.List;

public record NexusPlanRequiredCodeRule(String message) implements NexusPlanRule {
    @Override
    public List<String> check(NexusPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
