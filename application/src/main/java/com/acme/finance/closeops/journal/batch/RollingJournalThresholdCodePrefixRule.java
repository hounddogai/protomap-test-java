package com.acme.finance.closeops.journal.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingJournalThresholdCodePrefixRule(String prefix) implements RollingJournalThresholdRule {
    @Override
    public List<String> check(RollingJournalThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
