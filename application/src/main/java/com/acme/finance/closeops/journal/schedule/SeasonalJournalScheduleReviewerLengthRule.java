package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalJournalScheduleReviewerLengthRule(int maxLength) implements SeasonalJournalScheduleRule {
    @Override
    public List<String> check(SeasonalJournalSchedule item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
