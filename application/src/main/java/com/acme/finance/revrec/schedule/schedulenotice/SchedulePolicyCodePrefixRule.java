package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SchedulePolicyCodePrefixRule(String prefix) implements SchedulePolicyRule {
    @Override
    public List<String> check(SchedulePolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
