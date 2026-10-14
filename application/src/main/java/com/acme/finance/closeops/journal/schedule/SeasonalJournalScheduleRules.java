package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalJournalScheduleRules {
    private SeasonalJournalScheduleRules() {}

    public static SeasonalJournalScheduleValidator defaultSeasonalJournalScheduleValidator() {
        return new SeasonalJournalScheduleValidator(
                new ArrayList<>(List.of(
                        new SeasonalJournalScheduleRetriesRangeRule(64, 120),
                        new SeasonalJournalScheduleReviewerLengthRule(255),
                        new SeasonalJournalScheduleAllowedNameRule(new ArrayList<>(List.of("pending"))))));
    }
}
