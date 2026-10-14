package com.acme.finance.taxops.nexus.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NexusOverrideCodePrefixRule(String prefix) implements NexusOverrideRule {
    @Override
    public List<String> check(NexusOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
