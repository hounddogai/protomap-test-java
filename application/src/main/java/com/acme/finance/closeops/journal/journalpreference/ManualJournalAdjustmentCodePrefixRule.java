package com.acme.finance.closeops.journal.journalpreference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualJournalAdjustmentCodePrefixRule(String prefix) implements ManualJournalAdjustmentRule {
    @Override
    public List<String> check(ManualJournalAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
