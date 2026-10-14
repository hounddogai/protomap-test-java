package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalDraftChannelLengthRule(int maxLength) implements RegionalJournalDraftRule {
    @Override
    public List<String> check(RegionalJournalDraft item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
