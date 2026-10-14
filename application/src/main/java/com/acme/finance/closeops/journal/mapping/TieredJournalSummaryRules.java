package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public final class TieredJournalSummaryRules {
    private TieredJournalSummaryRules() {}

    public static TieredJournalSummaryValidator defaultTieredJournalSummaryValidator() {
        return new TieredJournalSummaryValidator(
                new ArrayList<>(List.of(
                        new TieredJournalSummaryCodePrefixRule("REF"),
                        new TieredJournalSummaryInterestRateRangeRule(8.8, 1235.5),
                        new TieredJournalSummaryTitleLengthRule(1000),
                        new TieredJournalSummaryRequiredTitleRule("tiered journal summary needs this field"))));
    }
}
