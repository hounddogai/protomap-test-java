package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalJournalDraftRules {
    private SeasonalJournalDraftRules() {}

    public static SeasonalJournalDraftValidator defaultSeasonalJournalDraftValidator() {
        return new SeasonalJournalDraftValidator(
                new ArrayList<>(List.of(
                        new SeasonalJournalDraftRequiredCodeRule("seasonal journal draft needs a value"),
                        new SeasonalJournalDraftStartsAtRangeRule(16, 64),
                        new SeasonalJournalDraftRequiredTitleRule("seasonal journal draft needs a value"),
                        new SeasonalJournalDraftBookingDateRangeRule(80, 1000),
                        new SeasonalJournalDraftRequiredNameRule("seasonal journal draft needs an entry"))));
    }
}
