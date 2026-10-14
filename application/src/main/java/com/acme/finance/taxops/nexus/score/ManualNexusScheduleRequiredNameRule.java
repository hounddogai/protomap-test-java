package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public record ManualNexusScheduleRequiredNameRule(String message) implements ManualNexusScheduleRule {
    @Override
    public List<String> check(ManualNexusSchedule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
