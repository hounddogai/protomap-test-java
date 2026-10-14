package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record JournalTierCodePrefixRule(String prefix) implements JournalTierRule {
    @Override
    public List<String> check(JournalTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
