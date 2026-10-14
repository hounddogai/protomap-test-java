package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalLedgerRequiredTitleRule(String message) implements RegionalJournalLedgerRule {
    @Override
    public List<String> check(RegionalJournalLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
