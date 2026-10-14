package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;

public final class JournalRollupRules {
    private JournalRollupRules() {}

    public static JournalRollupValidator defaultJournalRollupValidator() {
        return new JournalRollupValidator(
                new ArrayList<>(List.of(
                        new JournalRollupUpdatedAtRangeRule(64, 86400),
                        new JournalRollupTimezoneLengthRule(32),
                        new JournalRollupInterestRateRangeRule(2.2, 4218.6),
                        new JournalRollupRequiredTitleRule("journal rollup needs a value"),
                        new JournalRollupRegionLengthRule(255),
                        new JournalRollupAllowedTimezoneRule(new ArrayList<>(List.of("rolling", "legacy", "manual"))))));
    }
}
