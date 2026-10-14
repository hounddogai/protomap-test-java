package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalDraftRequiredTitleRule(String message) implements RegionalJournalDraftRule {
    @Override
    public List<String> check(RegionalJournalDraft item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
