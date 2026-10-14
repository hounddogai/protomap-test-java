package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record JournalMetricCodePrefixRule(String prefix) implements JournalMetricRule {
    @Override
    public List<String> check(JournalMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
