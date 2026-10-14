package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record JournalEstimateCodePrefixRule(String prefix) implements JournalEstimateRule {
    @Override
    public List<String> check(JournalEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
