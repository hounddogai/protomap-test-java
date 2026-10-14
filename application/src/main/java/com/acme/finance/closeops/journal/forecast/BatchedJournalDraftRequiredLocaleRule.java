package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record BatchedJournalDraftRequiredLocaleRule(String message) implements BatchedJournalDraftRule {
    @Override
    public List<String> check(BatchedJournalDraft item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
