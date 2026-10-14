package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedScheduleSummaryCodePrefixRule(String prefix) implements CappedScheduleSummaryRule {
    @Override
    public List<String> check(CappedScheduleSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
