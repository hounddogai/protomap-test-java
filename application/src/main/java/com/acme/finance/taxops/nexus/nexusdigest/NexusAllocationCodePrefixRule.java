package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NexusAllocationCodePrefixRule(String prefix) implements NexusAllocationRule {
    @Override
    public List<String> check(NexusAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
