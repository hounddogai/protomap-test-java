package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public record JournalSummaryRequiredPhoneRule(String message) implements JournalSummaryRule {
    @Override
    public List<String> check(JournalSummary item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
