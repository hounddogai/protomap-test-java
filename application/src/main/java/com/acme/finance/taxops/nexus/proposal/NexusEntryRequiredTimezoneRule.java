package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.List;

public record NexusEntryRequiredTimezoneRule(String message) implements NexusEntryRule {
    @Override
    public List<String> check(NexusEntry item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
