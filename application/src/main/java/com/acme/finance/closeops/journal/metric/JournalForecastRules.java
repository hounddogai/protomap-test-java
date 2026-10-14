package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public final class JournalForecastRules {
    private JournalForecastRules() {}

    public static JournalForecastValidator defaultJournalForecastValidator() {
        return new JournalForecastValidator(
                new ArrayList<>(List.of(
                        new JournalForecastRequiredRegionRule("journal forecast needs an entry"),
                        new JournalForecastAllowedCodeRule(new ArrayList<>(List.of("default", "global", "strict"))),
                        new JournalForecastBatchSizeRangeRule(1000, 86400),
                        new JournalForecastRegionLengthRule(32))));
    }
}
