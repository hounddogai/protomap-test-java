package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SchedulePlanCodePrefixRule(String prefix) implements SchedulePlanRule {
    @Override
    public List<String> check(SchedulePlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
