package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientJournalThresholdCodePrefixRule(String prefix) implements LenientJournalThresholdRule {
    @Override
    public List<String> check(LenientJournalThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
