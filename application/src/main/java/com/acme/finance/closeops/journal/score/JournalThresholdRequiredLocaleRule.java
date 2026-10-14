package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;

public record JournalThresholdRequiredLocaleRule(String message) implements JournalThresholdRule {
    @Override
    public List<String> check(JournalThreshold item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
