package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public final class RegionalJournalForecastRules {
    private RegionalJournalForecastRules() {}

    public static RegionalJournalForecastValidator defaultRegionalJournalForecastValidator() {
        return new RegionalJournalForecastValidator(
                new ArrayList<>(List.of(
                        new RegionalJournalForecastRequiredCodeRule("regional journal forecast needs a value"),
                        new RegionalJournalForecastCodeLengthRule(3600),
                        new RegionalJournalForecastRequiredSourceRule("regional journal forecast needs an entry"),
                        new RegionalJournalForecastRetriesRangeRule(64, 255),
                        new RegionalJournalForecastCodePrefixRule("X"),
                        new RegionalJournalForecastSourceLengthRule(80))));
    }
}
