package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalLedgerTitleLengthRule(int maxLength) implements RegionalJournalLedgerRule {
    @Override
    public List<String> check(RegionalJournalLedger item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
