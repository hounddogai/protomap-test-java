package com.acme.finance.taxops.nexus.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record NexusOverrideRequiredCodeRule(String message) implements NexusOverrideRule {
    @Override
    public List<String> check(NexusOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
