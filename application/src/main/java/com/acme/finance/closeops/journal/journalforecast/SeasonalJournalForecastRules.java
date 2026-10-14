package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalJournalForecastRules {
    private SeasonalJournalForecastRules() {}

    public static SeasonalJournalForecastValidator defaultSeasonalJournalForecastValidator() {
        return new SeasonalJournalForecastValidator(
                new ArrayList<>(List.of(
                        new SeasonalJournalForecastRequiredEntityCodeRule("seasonal journal forecast needs this field"),
                        new SeasonalJournalForecastUpdatedAtRangeRule(64, 255),
                        new SeasonalJournalForecastCodePrefixRule("ACM"),
                        new SeasonalJournalForecastLabelLengthRule(255),
                        new SeasonalJournalForecastRequiredLabelRule("seasonal journal forecast needs this field"),
                        new SeasonalJournalForecastEntityCodeLengthRule(80))));
    }
}
