package com.acme.finance.taxops.nexus.entry;

import java.util.ArrayList;
import java.util.List;

public record NexusRequestRequiredCodeRule(String message) implements NexusRequestRule {
    @Override
    public List<String> check(NexusRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
