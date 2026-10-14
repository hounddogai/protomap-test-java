package com.acme.finance.taxops.nexus.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NexusSegmentCodePrefixRule(String prefix) implements NexusSegmentRule {
    @Override
    public List<String> check(NexusSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
