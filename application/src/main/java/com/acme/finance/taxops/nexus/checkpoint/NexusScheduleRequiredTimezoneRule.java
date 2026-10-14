package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record NexusScheduleRequiredTimezoneRule(String message) implements NexusScheduleRule {
    @Override
    public List<String> check(NexusSchedule item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
