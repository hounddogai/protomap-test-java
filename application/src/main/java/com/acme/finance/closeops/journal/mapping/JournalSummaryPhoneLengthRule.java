package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public record JournalSummaryPhoneLengthRule(int maxLength) implements JournalSummaryRule {
    @Override
    public List<String> check(JournalSummary item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
