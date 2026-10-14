package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NexusPreferenceCodePrefixRule(String prefix) implements NexusPreferenceRule {
    @Override
    public List<String> check(NexusPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
