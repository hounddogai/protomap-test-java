package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record JournalScheduleCodePrefixRule(String prefix) implements JournalScheduleRule {
    @Override
    public List<String> check(JournalSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
