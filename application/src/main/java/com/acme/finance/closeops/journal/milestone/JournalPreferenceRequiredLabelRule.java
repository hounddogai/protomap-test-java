package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public record JournalPreferenceRequiredLabelRule(String message) implements JournalPreferenceRule {
    @Override
    public List<String> check(JournalPreference item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
