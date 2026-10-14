package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record WeightedJournalPreferenceRequiredCodeRule(String message) implements WeightedJournalPreferenceRule {
    @Override
    public List<String> check(WeightedJournalPreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
