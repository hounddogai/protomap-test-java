package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record WeightedJournalPreferenceNameLengthRule(int maxLength) implements WeightedJournalPreferenceRule {
    @Override
    public List<String> check(WeightedJournalPreference item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
