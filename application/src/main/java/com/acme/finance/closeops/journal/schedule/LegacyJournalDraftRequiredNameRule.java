package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record LegacyJournalDraftRequiredNameRule(String message) implements LegacyJournalDraftRule {
    @Override
    public List<String> check(LegacyJournalDraft item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
