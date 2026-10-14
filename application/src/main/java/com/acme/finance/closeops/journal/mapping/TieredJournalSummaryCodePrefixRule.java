package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredJournalSummaryCodePrefixRule(String prefix) implements TieredJournalSummaryRule {
    @Override
    public List<String> check(TieredJournalSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
