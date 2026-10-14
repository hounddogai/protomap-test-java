package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public record TieredJournalSummaryTitleLengthRule(int maxLength) implements TieredJournalSummaryRule {
    @Override
    public List<String> check(TieredJournalSummary item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
