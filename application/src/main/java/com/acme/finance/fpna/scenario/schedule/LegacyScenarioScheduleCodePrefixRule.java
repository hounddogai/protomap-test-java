package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyScenarioScheduleCodePrefixRule(String prefix) implements LegacyScenarioScheduleRule {
    @Override
    public List<String> check(LegacyScenarioSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
