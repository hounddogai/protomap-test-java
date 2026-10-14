package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingJournalClaimCodePrefixRule(String prefix) implements PendingJournalClaimRule {
    @Override
    public List<String> check(PendingJournalClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
