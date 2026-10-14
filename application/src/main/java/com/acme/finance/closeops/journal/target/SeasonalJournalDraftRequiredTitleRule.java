package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalJournalDraftRequiredTitleRule(String message) implements SeasonalJournalDraftRule {
    @Override
    public List<String> check(SeasonalJournalDraft item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
