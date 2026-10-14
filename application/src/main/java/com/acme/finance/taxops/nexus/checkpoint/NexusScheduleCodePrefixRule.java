package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NexusScheduleCodePrefixRule(String prefix) implements NexusScheduleRule {
    @Override
    public List<String> check(NexusSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
