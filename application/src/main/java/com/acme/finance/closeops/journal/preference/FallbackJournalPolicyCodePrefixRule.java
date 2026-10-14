package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackJournalPolicyCodePrefixRule(String prefix) implements FallbackJournalPolicyRule {
    @Override
    public List<String> check(FallbackJournalPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
