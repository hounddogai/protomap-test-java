package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public record JournalSummaryBookingDateRangeRule(int min, int max) implements JournalSummaryRule {
    @Override
    public List<String> check(JournalSummary item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
