package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record WeightedJournalPreferenceActiveGuardRule(int limit) implements WeightedJournalPreferenceRule {
    @Override
    public List<String> check(WeightedJournalPreference item) {
        if (item.isActive() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while active", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
