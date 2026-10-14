package com.acme.finance.fpna.scenario.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveScenarioScheduleCodePrefixRule(String prefix) implements AdaptiveScenarioScheduleRule {
    @Override
    public List<String> check(AdaptiveScenarioSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
