package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public record ManualNexusScheduleRequiredCodeRule(String message) implements ManualNexusScheduleRule {
    @Override
    public List<String> check(ManualNexusSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
