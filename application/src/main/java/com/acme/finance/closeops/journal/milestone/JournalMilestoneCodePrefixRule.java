package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record JournalMilestoneCodePrefixRule(String prefix) implements JournalMilestoneRule {
    @Override
    public List<String> check(JournalMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
