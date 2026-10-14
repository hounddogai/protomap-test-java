package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalJournalDraftBookingDateRangeRule(int min, int max) implements SeasonalJournalDraftRule {
    @Override
    public List<String> check(SeasonalJournalDraft item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
