package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NexusTargetCodePrefixRule(String prefix) implements NexusTargetRule {
    @Override
    public List<String> check(NexusTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
