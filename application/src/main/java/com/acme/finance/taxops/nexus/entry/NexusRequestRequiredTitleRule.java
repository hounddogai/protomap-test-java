package com.acme.finance.taxops.nexus.entry;

import java.util.ArrayList;
import java.util.List;

public record NexusRequestRequiredTitleRule(String message) implements NexusRequestRule {
    @Override
    public List<String> check(NexusRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
