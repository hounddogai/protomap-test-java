package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalDraftRequiredChannelRule(String message) implements RegionalJournalDraftRule {
    @Override
    public List<String> check(RegionalJournalDraft item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
