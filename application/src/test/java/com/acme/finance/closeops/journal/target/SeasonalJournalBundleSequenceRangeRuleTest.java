package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalJournalBundleSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        SeasonalJournalBundleSequenceRangeRule rule = new SeasonalJournalBundleSequenceRangeRule(32, 120);
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
