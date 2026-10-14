package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record LegacyJournalDraftRequiredCodeRule(String message) implements LegacyJournalDraftRule {
    @Override
    public List<String> check(LegacyJournalDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
