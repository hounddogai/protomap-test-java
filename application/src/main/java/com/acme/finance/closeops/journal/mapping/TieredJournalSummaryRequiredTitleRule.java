package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public record TieredJournalSummaryRequiredTitleRule(String message) implements TieredJournalSummaryRule {
    @Override
    public List<String> check(TieredJournalSummary item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
