package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduleMilestoneCodePrefixRule(String prefix) implements ScheduleMilestoneRule {
    @Override
    public List<String> check(ScheduleMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
