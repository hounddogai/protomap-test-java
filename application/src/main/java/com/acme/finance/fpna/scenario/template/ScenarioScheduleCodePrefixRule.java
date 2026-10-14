package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScenarioScheduleCodePrefixRule(String prefix) implements ScenarioScheduleRule {
    @Override
    public List<String> check(ScenarioSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
