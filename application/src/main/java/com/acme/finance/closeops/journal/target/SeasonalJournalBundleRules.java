package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalJournalBundleRules {
    private SeasonalJournalBundleRules() {}

    public static SeasonalJournalBundleValidator defaultSeasonalJournalBundleValidator() {
        return new SeasonalJournalBundleValidator(
                new ArrayList<>(List.of(
                        new SeasonalJournalBundleTitleLengthRule(80),
                        new SeasonalJournalBundleAllowedCodeRule(new ArrayList<>()),
                        new SeasonalJournalBundleSequenceRangeRule(3600, 3600),
                        new SeasonalJournalBundleRequiredCodeRule("seasonal journal bundle needs an entry"),
                        new SeasonalJournalBundleSourceLengthRule(3600),
                        new SeasonalJournalBundleCodeLengthRule(1000))));
    }
}
