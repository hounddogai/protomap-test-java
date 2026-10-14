package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduleBundleCodePrefixRule(String prefix) implements ScheduleBundleRule {
    @Override
    public List<String> check(ScheduleBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
