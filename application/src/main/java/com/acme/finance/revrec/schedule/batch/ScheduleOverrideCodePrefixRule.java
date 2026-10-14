package com.acme.finance.revrec.schedule.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduleOverrideCodePrefixRule(String prefix) implements ScheduleOverrideRule {
    @Override
    public List<String> check(ScheduleOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
