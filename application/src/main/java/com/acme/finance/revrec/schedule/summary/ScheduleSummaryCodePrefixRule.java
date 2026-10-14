package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduleSummaryCodePrefixRule(String prefix) implements ScheduleSummaryRule {
    @Override
    public List<String> check(ScheduleSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
