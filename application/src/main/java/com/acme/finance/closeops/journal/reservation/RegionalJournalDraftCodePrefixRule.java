package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalJournalDraftCodePrefixRule(String prefix) implements RegionalJournalDraftRule {
    @Override
    public List<String> check(RegionalJournalDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
