package com.acme.finance.cashmgmt.sweep.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SweepSummaryCodePrefixRule(String prefix) implements SweepSummaryRule {
    @Override
    public List<String> check(SweepSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
