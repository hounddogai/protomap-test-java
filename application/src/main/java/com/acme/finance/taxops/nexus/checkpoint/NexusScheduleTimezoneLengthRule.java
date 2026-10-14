package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record NexusScheduleTimezoneLengthRule(int maxLength) implements NexusScheduleRule {
    @Override
    public List<String> check(NexusSchedule item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
