package com.acme.finance.revrec.schedule.item;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduleItemCodePrefixRule(String prefix) implements ScheduleItemRule {
    @Override
    public List<String> check(ScheduleItem item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
